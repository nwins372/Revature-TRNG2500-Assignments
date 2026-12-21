// Var uses global scope
console.log("Demo of var");
var x = 1;

console.log(x);

if (true) {
    var x = 2;
    console.log(x);
}
console.log(x);

// Let uses block level scope
console.log("Demo of let: ");
let y = 10;

console.log(y);

if (true) {
    let y = 12;
    console.log(y);
}

console.log(y);

console.log("\n======================== DATATYPES");

let n = 123;
console.log(n);

let m = 1.2313;
console.log(m);

// Divide by 0 = Infinity
console.log(n / 0);

// Non-number divided by number Returns NaN
console.log("Jamie" / 2);

let str = "Hello";
let str2 = " Some String";
let str3 = `We are going to embed another string ${str}`;
console.log(str3);


let b = true;
let c = false;
console.log(b);
console.log(c);
console.log(b+c);
console.log(b/c);

let d = 2 > 3;
console.log(d);

let h = null;
console.log(h);

h = undefined;
console.log(h);

console.log("\n======================== DATATYPES (Cont.)");

console.log(typeof undefined);
console.log(typeof 0);
console.log(typeof str);
console.log(typeof 10n);

console.log(typeof true);
console.log(typeof null);