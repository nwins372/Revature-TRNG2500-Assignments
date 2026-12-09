// Type coercion changes 1 type to another: implicit coercion and explicit coercion

console.log("IMPLICIT CONVERSION");
// Number to String

let num = 3;
let str = "abc";

// Concatentation will happen (number converted into String)
let result = num + str;
console.log(result);

// String to Number
let x = "50";
let y = 10;

// Plus sign = concatenation, minus sign = arithmetic operation
let sum = x + y;
let diff = x - y;
let prod = x * y;
let div = x / y;
console.log(`x + y = ${sum}`);
console.log(`x - y = ${diff}`);
console.log(`x * y = ${prod}`);
console.log(`x / y = ${div}`);

console.log("\n============================\n")
let b = true;
let z = 4;
let res2 = b + z;
console.log(res2);
console.log("Type of boolean + number: " + typeof res2);

console.log("\nEXPLICIT CONVERSION\n");

// String to Number
let str2 = "100";
let num2 = Number(str2);
console.log(num2);
console.log(`Type of num: ${typeof num2}`);


// number to string
let marks = 50;
let marksStr = String(marks);
console.log(`Type of marks: ${typeof marks}`);
console.log(marksStr);
console.log(`Typeof marksStr: ${typeof marksStr}`);

// Number to Boolean
let bNum = 1;
let boolVal = Boolean(bNum);
console.log(`Type of num: ${typeof bNum}`);
console.log(boolVal);
console.log(`Type of boolVal: ${typeof boolVal}`);