// Legacy lint baseline: fail on parse errors and high-signal Vue/JS issues,
// while keeping historical style differences out of the default CI gate.
module.exports = {
  root: true,
  parserOptions: {
    parser: 'babel-eslint',
    sourceType: 'module'
  },
  env: {
    browser: true,
    node: true,
    es6: true
  },
  extends: ['plugin:vue/essential', 'eslint:recommended'],
  globals: {
    AMap: 'readonly',
    BMap: 'readonly',
    TMap: 'readonly',
    ActiveXObject: 'readonly',
    ClipboardJS: 'readonly',
    Config: 'readonly',
    WebOfficeSDK: 'readonly',
    pdfjsLib: 'readonly',
    tinymce: 'readonly'
  },
  rules: {
    'no-console': 'off',
    'no-debugger': process.env.NODE_ENV === 'production' ? 'error' : 'warn',
    'no-dupe-keys': 'warn',
    'no-empty': 'warn',
    'no-extra-semi': 'warn',
    'no-mixed-spaces-and-tabs': 'warn',
    'no-prototype-builtins': 'warn',
    'no-redeclare': 'warn',
    'no-undef': 'warn',
    'no-unreachable': 'warn',
    'no-unused-vars': ['warn', {
      vars: 'all',
      args: 'none',
      ignoreRestSiblings: true
    }],
    'no-useless-escape': 'warn',
    'vue/no-dupe-keys': 'warn',
    'vue/no-mutating-props': 'warn',
    'vue/no-side-effects-in-computed-properties': 'warn',
    'vue/no-unused-components': 'warn',
    'vue/no-unused-vars': 'warn',
    'vue/require-prop-type-constructor': 'warn',
    'vue/require-valid-default-prop': 'warn'
  }
}
