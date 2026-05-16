# Minimal single-type repro

A stripped-down reproduction with a single type and three fields, all of which
trigger the `trimDescription` silent-drop bug. Use this if you want to verify
quickly without the full booking/payments schema.

## Run

```sh
cd minimal
npx graphql-codegen --config codegen.yml
```

Inspect the generated output — all three `@GraphQLDescription(...)` annotations
will be missing from the Kotlin file.
