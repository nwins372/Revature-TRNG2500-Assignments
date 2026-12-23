let marks = [80, 100, 86, 74];

// Copying an array using spread operator
let copiedMarks = [...marks];

console.log(marks);
console.log(copiedMarks);

// Combine 2 arrays with spread
let arr1 = [1, 2, 3, 4];
let arr2 = [10, 20, 30, 40];
let arr3 = [...arr1, ...arr2];

console.log(`Combined array ${arr3}`);
console.log(`Max of array: ${Math.max(...arr3)}`);

// Rest operator
console.log("\n");

function displayStudent(name, age, ...subjects) {
    console.log(`Name: ${name}`);
    console.log(`Age: ${age}`);
    console.log(`Subjects: ${subjects}`);
}

displayStudent("jamie", 29, "Math", "Physics", "History");

