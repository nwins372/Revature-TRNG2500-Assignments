export {};

// tuple creation and typing
let person : [string, number] = ["Walter", 44];

// destructuring of tuple
const [name, age] = person;

console.log(typeof person);
console.log(name.toUpperCase());
console.log(age * 2);

// Requires speciifc order, gives error
// person = [240, "Pathcjucow"];

type Point = readonly [x: number, y: number];
const origin : Point = [0, 0];

console.log(origin);

//origin = [1, 5];