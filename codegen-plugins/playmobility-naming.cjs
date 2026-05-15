const utils = require('@playmobility/gqlkc-utils');

module.exports = {
  plugin(schema, documents, config) {
    // Pure naming-convention pass: rename conflicting union tags using
    // playmobility's standard mapping. Returns a Kotlin source fragment that
    // graphql-codegen appends to the main file.
    const lines = [];
    const types = schema.getTypeMap();
    for (const name of Object.keys(types)) {
      if (name.startsWith('__')) continue;
      const ident = utils.toKotlinIdent(name);
      if (ident !== name) {
        lines.push(`// playmobility-naming: ${name} -> ${ident}`);
      }
    }
    return lines.join('\n') + '\n';
  },
};
