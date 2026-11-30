'use strict';

module.exports = function admissionRows(manifest) {
  if (!manifest || typeof manifest !== 'object') return null;
  for (const key of ['classes', 'accepted', 'entries', 'rows']) {
    if (Array.isArray(manifest[key])) return manifest[key];
  }
  return null;
};
