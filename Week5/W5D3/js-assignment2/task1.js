// Create a product object
const product = {
  id: 101,
  name: "Wireless Mouse",
  price: 799.5,
  inStock: true,
  tags: ["electronics", "accessories"],
  createdOn: new Date(),
  discount: undefined,
  getLabel() {
    return `${this.name} ($${this.price})`;
  }
};

console.log("Original object:", product);
console.log("getLabel():", product.getLabel());

// Convert to JSON string
const jsonString = JSON.stringify(product);
console.log("\nJSON string:");
console.log(jsonString);

// Convert back to an object
const parsed = JSON.parse(jsonString);
console.log("\nParsed object:", parsed);
console.log("Parsed createdOn:", parsed.createdOn);
console.log("Parsed discount:", parsed.discount);
console.log("Parsed getLabel:", parsed.getLabel);

/*
WHAT HAPPENED AND WHY:

1. getLabel() — GONE. JSON only supports data, not functions. JSON.stringify()
   silently drops properties whose value is a function, so the method does not
   appear in the string and therefore does not exist after JSON.parse().

2. discount — GONE. Its value was undefined. undefined is not a valid JSON
   value, so JSON.stringify() omits keys whose value is undefined (this also
   happens for Symbol values). After parsing, the key is simply absent.

3. createdOn — CONVERTED TO A STRING. Date objects have a toJSON() method, so
   JSON.stringify() calls it and stores an ISO 8601 string such as
   "2026-12-11T10:15:30.000Z". After JSON.parse() it is a plain string, NOT a
   Date. To restore it you must do: new Date(parsed.createdOn).
*/