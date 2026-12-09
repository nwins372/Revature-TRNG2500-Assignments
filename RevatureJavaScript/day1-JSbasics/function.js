function myFunc(a, b) {
    return a / b;
}

const myFuncVal = myFunc(10, 20);
console.log(`Result of myFunc(10, 20): ${myFuncVal}`);

// Function as expression
const square = function (x) {
    return x * x;
}

const squareVal = square(4);
console.log(`Result of square(4): ${squareVal}`);

function toCelsius (fahrenheit) {
    return (fahrenheit - 32) * 5 / 9;
}

let tempFarenheit = 32;
console.log(`32F is ${toCelsius(tempFarenheit)}C`);


const hello = () => { return "Hello World";}
console.log(`hello: ${hello()}`);

const hello1 = (val) => {return `Hello ${val}`;}

console.log(`Hello: ${hello1("Cognizant")}`);