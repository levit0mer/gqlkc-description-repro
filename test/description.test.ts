import { readFileSync } from 'node:fs';
import { execSync } from 'node:child_process';
import { join } from 'node:path';

describe('@GraphQLDescription codegen output', () => {
  beforeAll(() => {
    execSync('npx graphql-codegen --config codegen.yml', { stdio: 'inherit' });
  });

  const generated = readFileSync(join(__dirname, '..', 'generated', 'Schema.kt'), 'utf8');

  it('emits @GraphQLDescription for fields whose description starts with a digit', () => {
    expect(generated).toContain('@param:GraphQLDescription("3D Secure verification status returned by the PSP.")');
  });

  it('emits @GraphQLDescription for fields whose description starts with a parenthesis', () => {
    expect(generated).toContain('@param:GraphQLDescription("(Deprecated) Use paymentVerification instead.")');
  });

  it('emits a populated @Deprecated reason', () => {
    expect(generated).toContain('@Deprecated("(internal) replaced by paymentVerification in v3")');
  });
});
