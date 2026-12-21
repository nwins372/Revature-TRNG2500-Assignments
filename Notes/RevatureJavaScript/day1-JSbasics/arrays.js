let myArray = [1, 2, 3, 4];
console.log(`MyArray before push ${myArray}`);

console.log("All of these methods are mutating. Modifies the array in-place.\n");

myArray.push(5);
console.log(`MyArray after push ${myArray}`);

myArray.pop();
console.log(`MyArray after pop ${myArray}`);

myArray.shift();
console.log(`MyArray after shift ${myArray}`);

myArray.unshift(0);
console.log(`MyArray after unshift ${myArray}`);

myArray.splice(1, 2, 5);
console.log(`MyArray after splice ${myArray}`);

myArray.sort((x, y) => x - y);
console.log(`MyArray after sort ${myArray}`);

myArray.reverse();
console.log(`MyArray after reverse ${myArray}`);

//////////////////////////////////////////////////////////////////////////////////////

console.log("\nThese methods are non-mutating\n");
let myArray2 = [1, 2, 3, 4];
let doubledArray = myArray2.map((x) => x * 2);
console.log(`Original Array: ${myArray2}`);
console.log(`Doubled Array: ${doubledArray}`);

let filteredArray = myArray2.filter((x) => x > 2);
console.log(`Original Array: ${myArray2}`);
console.log(`Filtered Array: ${filteredArray}`);

let slicedArray = myArray2.slice(1, 3);
console.log(`Original Array: ${myArray2}`);
console.log(`Sliced Array: ${slicedArray}`);

console.log();

let myArray3 = [5, 6, 7, 8];
let concatArray = myArray2.concat(myArray3);
console.log(`First Array: ${myArray2}`);
console.log(`Second Array: ${myArray2}`);
console.log(`Concatened Array ${concatArray}`);

console.log("\nReduce()\n");
let reducedArray = myArray2.reduce((x, y) => x + y, 0);
console.log(reducedArray);

let result = myArray.find((x) => x > 2);
console.log(`Result: ${result}`);

let randomArray = [1, 34, 298, 28, 341];
let toSortedArray = randomArray.toSorted((x, y) => x - y);
console.log(`Original Array: ${randomArray}`);
console.log(`Sorted Array: ${toSortedArray}`);

let toReversedArray = randomArray.toReversed();
console.log(`toReversedArray: ${toReversedArray}`);