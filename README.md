# gqlkc-description-repro

Minimal reproduction for a description-handling edge case in
[`@expediagroup/graphql-kotlin-codegen`](https://github.com/ExpediaGroup/graphql-kotlin-codegen).
Extracted from the `playmobility` Kotlin booking/payments services.

When the GraphQL plugin runs against a schema where descriptions start with
non-letter characters (digits, parentheses, brackets, backticks, `@`, etc.),
those descriptions are silently dropped from the generated Kotlin and
`@Deprecated(reason: ...)` becomes `@Deprecated("")`.

## Prerequisites

- Node.js >= 20
- npm >= 10

## Reproduce in one line

```sh
git clone https://github.com/levit0mer/gqlkc-description-repro
cd gqlkc-description-repro
npm install
npx graphql-codegen --config codegen.yml
diff expected/Schema.kt generated/Schema.kt
```

Or use the bundled verify script:

```sh
npm install
npm run verify
```

## What you'll see

`generated/Schema.kt` is missing every `@GraphQLDescription(...)` annotation
that came from a description starting with a non-letter character, and the
`@Deprecated` annotation has an empty `reason`. `expected/Schema.kt` shows
what should have been generated.

## Smaller repro

If you just want a single type, see [`minimal/`](./minimal/):

```sh
cd minimal
npx graphql-codegen --config codegen.yml
```

## Project layout

| Path | What it is |
|---|---|
| `schema/` | Multi-file booking/payments GraphQL schema (real shape, real descriptions) |
| `codegen.yml` | `@graphql-codegen/cli` config wiring the EG plugin + a small naming-convention plugin |
| `codegen-plugins/playmobility-naming.cjs` | Naming-convention pass we run after the EG plugin |
| `expected/Schema.kt` | The Kotlin we'd expect codegen to produce |
| `generated/` | Codegen output (gitignored) |
| `test/description.test.ts` | Jest assertions on the generated file |
| `scripts/verify.sh` | Runs codegen and diffs against `expected/` |
| `.github/workflows/ci.yml` | CI: install, codegen, verify |

## Investigation

Tracing through the EG plugin source, the relevant helper appears to be
`trimDescription` in `src/annotations/build-annotations.ts`:

```ts
export function trimDescription(description?: string) {
  return (
    description
      ?.split("\n")
      .map((str) => str.trim().replaceAll('"', "").replaceAll("\\", ""))
      .find((str) => str.match(/^[a-zA-Z]/)) ?? ""
  );
}
```

The `.find(... /^[a-zA-Z]/)` looks like it was meant to skip blank/whitespace
lines but also drops any line that legitimately starts with a non-letter
character. Same helper is used by `build-description-annotation.ts` for both
`@GraphQLDescription` and `@Deprecated`, which is why the deprecation reason
goes empty too.

Filed upstream as ExpediaGroup/graphql-kotlin-codegen#TBD.

## License

Apache-2.0 — see [LICENSE](./LICENSE).
