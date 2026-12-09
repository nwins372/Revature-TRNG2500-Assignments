// ============================================================================
// JAVASCRIPT LESSON: CALLBACKS & HIGHER-ORDER FUNCTIONS
// ============================================================================
// Welcome! In JavaScript, functions are "first-class citizens."
// This means you can treat a function just like any other variable (like a
// string or a number): you can store it in a variable, pass it into another
// function, or even return it from a function!

// ----------------------------------------------------------------------------
// PART 1: WHAT IS A CALLBACK FUNCTION?
// ----------------------------------------------------------------------------
// A CALLBACK function is simply a function that is passed as an argument
// into another function, to be "called back" (executed) later.

// Here are two simple functions we will use as callbacks:
function sayHello(name) {
  console.log("Hello, " + name + "! Welcome to class.");
}

function sayGoodbye(name) {
  console.log("Goodbye, " + name + "! Have a great day.");
}

// ----------------------------------------------------------------------------
// PART 2: WHAT IS A HIGHER-ORDER FUNCTION?
// ----------------------------------------------------------------------------
// A HIGHER-ORDER FUNCTION (HOF) is a function that does at least one of two things:
//   1. Takes one or more functions as arguments (callbacks).
//   2. Returns a function as its result.

// 'processStudent' is a Higher-Order Function because it accepts 'actionCallback'
// (a function) as its second parameter.
function processStudent(studentName, actionCallback) {
  console.log("\n--- Processing student: " + studentName + " ---");
  // Now we invoke (call) the function that was passed in!
  actionCallback(studentName);
}

// Let's pass 'sayHello' as a callback.
// NOTICE: Do NOT put parentheses () after sayHello here! We are passing the
// function definition itself, not calling it yet.
processStudent("Alice", sayHello);

// We can reuse the exact same Higher-Order Function with a DIFFERENT callback!
processStudent("Bob", sayGoodbye);

// ----------------------------------------------------------------------------
// PART 3: ANONYMOUS & ARROW FUNCTIONS AS CALLBACKS
// ----------------------------------------------------------------------------
// You don't always have to define a callback beforehand. You can write an
// inline anonymous function (or arrow function) directly inside the call.

processStudent("Charlie", function(name) {
  console.log("Great job on your homework, " + name + "!");
});

// Using modern ES6 arrow function syntax (very common in real-world JS):
processStudent("Diana", (name) => {
  console.log(name + " just leveled up in JavaScript!");
});

// ----------------------------------------------------------------------------
// PART 4: BUILT-IN HIGHER-ORDER FUNCTIONS IN JAVASCRIPT
// ----------------------------------------------------------------------------
// JavaScript arrays come with super useful Higher-Order Functions built right in,
// such as .forEach(), .map(), and .filter().

const scores = [72, 88, 95, 64, 100];
console.log("\nOriginal Test Scores:", scores);

// 1. .filter() takes a callback that returns true or false.
// It creates a new array with only the items that pass the test.
const passingScores = scores.filter((score) => score >= 75);
console.log("Passing Scores (>= 75):", passingScores);

// 2. .map() takes a callback and transforms every item in the array.
// Let's give every student 5 bonus points (capped at 100):
const curvedScores = scores.map((score) => Math.min(score + 5, 100));
console.log("Curved Scores (+5 bonus):", curvedScores);

// ----------------------------------------------------------------------------
// PART 5: HIGHER-ORDER FUNCTIONS THAT RETURN A FUNCTION
// ----------------------------------------------------------------------------
// Remember the second rule of Higher-Order Functions? A function can also
// CREATE and RETURN a brand new function!

function createMultiplier(multiplier) {
  // This inner function "remembers" the 'multiplier' variable (a closure)
  return function(number) {
    return number * multiplier;
  };
}

const double = createMultiplier(2); // 'double' is now a function!
const triple = createMultiplier(3); // 'triple' is now a function!

console.log("\n--- Function Factory Example ---");
console.log("Double 7 is:", double(7)); // Outputs: 14
console.log("Triple 7 is:", triple(7)); // Outputs: 21

// ============================================================================
// SUMMARY FOR YOUR NOTES:
// 1. Callback Function: A function passed INTO another function as an argument.
// 2. Higher-Order Function: A function that ACCEPTS a function or RETURNS one.
// 3. Why use them? They keep code clean, reusable, and flexible!
// ============================================================================


// PROMPT:
/*
Act as a JavaScript teacher. Your job is to generate a .js file with detailed comments that teaches a student 
that is a beginner in JavaScript about callback and higher order functions. Include examples and console.log() 
statements that help explain the concept to the student. For conciseness, ensure that the file is less than 200 
lines in total.
*/
