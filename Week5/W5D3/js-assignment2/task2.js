function isValidJSON(text) {
  try {
    JSON.parse(text);
    return true; // parsed without throwing
  } catch (err) {
    console.log(`Invalid JSON: ${err.message}`);
    return false;
  }
}

// 1. Valid
console.log(isValidJSON('{"name": "Asha", "age": 25}')); // true

// 2. Invalid — single quotes are not allowed; JSON strings must use double quotes.
console.log(isValidJSON("{'name': 'Asha'}")); // false

// 3. Invalid — trailing comma after the last property is not allowed.
console.log(isValidJSON('{"name": "Asha", "age": 25,}')); // false

// 4. Valid — a top-level array is valid JSON.
console.log(isValidJSON("[1, 2, 3]")); // true

// 5. Invalid — property names must be double-quoted strings, not bare identifiers.
console.log(isValidJSON('{name: "Asha"}')); // false