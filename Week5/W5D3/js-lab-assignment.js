// Task 1
console.log("\nTask 1");
function simpleInterest (P, R, T) {
    return (P * R * T) / 100;
}
function totalAmount(P, R, T) {
    return simpleInterest(P,R,T) + P;
}

// Prints out simple interest
console.log(simpleInterest(10000, 5, 2));

// prints out the total amount
console.log(totalAmount(10000, 5, 2));


// Task 2
console.log("\nTask 2");
const task2Number = 10;
if (task2Number % 2 == 0) console.log(`${task2Number} is EVEN`);
else console.log(`${task2Number} is ODD`);

// Task 3
console.log("\nTask 3");
const a = 25;
const b = 42;
const c = 17;

let largest;

if (a >= b && a >= c) {
  largest = a;
} else if (b >= a && b >= c) {
  largest = b;
} else {
  largest = c;
}

console.log("Numbers:", a, b, c);
console.log("Largest:", largest);

// Task 4
console.log("\nTask 4");
const marks = 82; // marks between 0 and 100

let grade;

if (marks >= 90) {
  grade = "A";
} else if (marks >= 75) {
  grade = "B";
} else if (marks >= 50) {
  grade = "C";
} else {
  grade = "Fail";
}

console.log("Marks:", marks);
console.log("Grade:", grade);

// Task 5

let factorialN = 5;

function factorial(N) {
let result = 1;
for ( i = 1; i <= factorialN; i++) {
    result *= i;
}
return result;
}

console.log("\nTask 5");
console.log(`Factorial of ${factorialN} is ${factorial(factorialN)}`);

// Task 6
console.log("\nTask 6");
let testStr = "Hello";
function reverseString(str) {
    return [...str].reverse().join("");
}

console.log(`Reversing string ${testStr} --> ${reverseString(testStr)}`);

// Task 7
console.log("\nTask 7");

let arr = [12, 5, 8, 21, 3];
console.log(Math.max(...arr));
console.log(arr.reduce((sum, curr) => sum + curr, 0));

// Task 8
console.log("\nTask 8");
function countVowels(str) {
  const vowels = "aeiou";
  let count = 0;

  const lowerStr = str.toLowerCase();

  for (let i = 0; i < lowerStr.length; i++) {
    if (vowels.includes(lowerStr[i])) {
      count++;
    }
  }
  return count;
}

const text = "JavaScript Programming";
console.log("String:", text);
console.log("Number of vowels:", countVowels(text));

// Task 9
console.log("\nTask 9");
const student = {
  name: "Bob Bobbington",
  rollNo: 101,
  marks: [85, 90, 78],

  // Method to compute average of the marks array
  getAverage() {
    let total = 0;
    for (let i = 0; i < this.marks.length; i++) {
      total += this.marks[i];
    }
    return total / this.marks.length;
  }
};

console.log("Student Details:");
console.log("Name:", student.name);
console.log("Roll No:", student.rollNo);
console.log("Marks:", student.marks);
console.log("Average:", student.getAverage());
