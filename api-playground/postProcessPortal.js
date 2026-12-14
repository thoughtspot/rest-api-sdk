const fs = require('fs');
const path = require('path');

// Optional headers that the spec publishes as APIMatic additional headers
// (x-additional-headers on a security scheme). APIMatic shows additional headers
// under Configurations > Additional Settings, but always marks them required,
// pre-fills the header name as the value and sends them on every call. These
// edits to the generated portal make each listed header optional: the field
// starts empty, is not required, and the header is sent only when it has a value.
const OPTIONAL_ADDITIONAL_HEADERS = ['X-Org-Selector'];

const DOCS_DIR = process.argv[2] || './build/static-portal/static/docs';

function escapeRegExp(text) {
  return text.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
}

// Liquid condition that is true only when the header has a non-empty value.
function hasValue(header) {
  const ref = `additionalConfig["${header}"]`;
  return `${ref} != nil and ${ref} != ""`;
}

function patchTemplate(text, header, counts) {
  const ref = escapeRegExp(`additionalConfig["${header}"]`);
  const name = escapeRegExp(header);
  let out = text;

  // HttpCallTemplate (the request Try It Out sends): ,"<header>":{{ ... | json: false }}
  const jsonHeader = new RegExp(`,"${name}":\\{\\{ ${ref} \\| json: false \\}\\}`, 'g');
  out = out.replace(jsonHeader, match => {
    counts.callTemplates += 1;
    return `{% if ${hasValue(header)} %}${match}{% endif %}`;
  });

  // Curl snippet: the previous line's " \<newline>" plus "  -H '<header>: {{ ... }}'".
  const curlHeader = new RegExp(` +\\\\\\n  -H '${name}: \\{\\{ ${ref}[^}]*\\}\\}'`, 'g');
  out = out.replace(curlHeader, match => {
    counts.curlTemplates += 1;
    return `{% if ${hasValue(header)} %}${match}{% endif %}`;
  });
  return out;
}

function walkStrings(node, visit) {
  if (Array.isArray(node)) {
    for (let i = 0; i < node.length; i += 1) {
      if (typeof node[i] === 'string') node[i] = visit(node[i]);
      else walkStrings(node[i], visit);
    }
  } else if (node && typeof node === 'object') {
    for (const key of Object.keys(node)) {
      if (typeof node[key] === 'string') node[key] = visit(node[key]);
      else walkStrings(node[key], visit);
    }
  }
}

function processDocsFile(filePath) {
  const doc = JSON.parse(fs.readFileSync(filePath, 'utf8'));
  const config = doc.DataModel && doc.DataModel.additionalConfig;
  const schema =
    doc.DataModelSchema &&
    doc.DataModelSchema.properties &&
    doc.DataModelSchema.properties.additionalConfig;
  let changed = false;

  for (const header of OPTIONAL_ADDITIONAL_HEADERS) {
    if (!config || !(header in config)) continue;

    // Start empty instead of pre-filled with the header name.
    config[header] = null;

    // Not required, and allowed to stay empty.
    if (schema) {
      if (Array.isArray(schema.required)) {
        schema.required = schema.required.filter(name => name !== header);
        if (schema.required.length === 0) delete schema.required;
      }
      if (schema.properties && schema.properties[header]) {
        schema.properties[header].type = ['string', 'null'];
      }
    }

    // Send the header only when it has a value.
    const counts = { callTemplates: 0, curlTemplates: 0 };
    walkStrings(doc, text =>
      text.includes(`additionalConfig["${header}"]`) ? patchTemplate(text, header, counts) : text,
    );
    if (counts.callTemplates === 0 || counts.curlTemplates === 0) {
      // APIMatic changed its output format: fail rather than publish a portal that
      // sends the header on every call.
      throw new Error(
        `${path.basename(filePath)}: found no ${header} request templates to patch ` +
          `(call ${counts.callTemplates}, curl ${counts.curlTemplates})`,
      );
    }
    console.log(
      `${path.basename(filePath)}: ${header} optional; patched ${counts.callTemplates} ` +
        `call and ${counts.curlTemplates} curl templates`,
    );
    changed = true;
  }

  if (changed) fs.writeFileSync(filePath, JSON.stringify(doc));
}

if (!fs.existsSync(DOCS_DIR)) {
  throw new Error(`Portal docs folder not found: ${DOCS_DIR}`);
}
for (const file of fs.readdirSync(DOCS_DIR)) {
  if (file.endsWith('.json')) processDocsFile(path.join(DOCS_DIR, file));
}
