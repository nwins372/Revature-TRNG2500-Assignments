function add(a, b) {
    return a + b;
}

function mult(a, b) {
    return a * b;
}

function sub(a, b) {
    return a - b;
}

function div(a, b) {
    return a / b;
}

function calculate(a, b, operation) {
    return operation(a, b);
}

console.log("\nTesting Callback & Higher Order Functions using Calculator Scenario");
console.log(`1 + 2 = ${calculate(1, 2, add)}`);
console.log(`3 x 4 = ${calculate(3, 4, mult)}`);
console.log(`30 - 5 = ${calculate(30, 5, sub)}`);
console.log(`121 / 11 = ${calculate(121, 11, div)}`);