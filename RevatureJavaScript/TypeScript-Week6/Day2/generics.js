"use strict";
// function displayAny(t: any) {
//    return t;
// }
// const result1 = displayAny(1);
// console.log(typeof result1);
// console.log(result1);
function display(value) {
    return value;
}
const r1 = display(2);
const r2 = display("Three");
const r3 = display(true);
const r4 = display(2);
// infer to the data type
console.log(r1, r2, r3, r4);
function getFirst(items) {
    if (items.length == 0) {
        return undefined;
    }
    else {
        return items[1];
    }
}
console.log();
console.log(getFirst([1, 2, 3]));
console.log(getFirst(['E', 'Q', 'R']));
console.log(getFirst([true, false, false]));
console.log(getFirst([]));
console.log();
function combine(first, second) {
    return [first, second];
}
const student = combine("Alice", 20);
const employee = combine(101, "Mike");
console.log(student);
console.log(employee);
console.log();
function getLengthOfPassedArray(passedArr) {
    return passedArr.length;
}
const testArr = [1, 2, 3];
console.log(getLengthOfPassedArray(testArr));
