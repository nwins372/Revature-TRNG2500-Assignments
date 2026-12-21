// function displayAny(t: any) {
//    return t;
// }

// const result1 = displayAny(1);
// console.log(typeof result1);
// console.log(result1);

function display<T> (value: T) : T {
    return value;
}

const r1 = display<number>(2);
const r2 = display<string>("Three");
const r3 = display<boolean>(true);
const r4 = display(2); 
// infer to the data type

console.log(r1, r2, r3, r4);

function getFirst<T>(items: T[]): T | undefined {
    if (items.length == 0) {
        return undefined;
    } else {
        return items[1];
    }
}
console.log();

console.log(getFirst([1, 2, 3]));
console.log(getFirst(['E', 'Q', 'R']));
console.log(getFirst([true, false, false]));
console.log(getFirst([]));

console.log();
function combine<T, U>(first: T, second: U) : [T, U] {
    return [first, second];
}

const student = combine("Alice", 20);
const employee = combine<number, string>(101, "Mike");

console.log(student);
console.log(employee);

console.log();
function getLengthOfPassedArray<T>(passedArr : T[]) : number {
    return passedArr.length;
}

const testArr : number[] = [1, 2, 3];

console.log(getLengthOfPassedArray(testArr));

function getLongest<T extends {length: number}>(first: T, second: T): T {
    return first.length > second.length ? first : second;
}

console.log( getLongest("Three", "Two") );
console.log( getLongest([5,6,7,8], [1,2,3]));

//booleans lack a length property
console.log();

class Box<T> {
    private value : T;
    constructor( value: T) {
        this.value = value;
    }

    getValue(): T {
        return this.value;
    }
}

const boxedString : Box<string> = new Box("Box");

console.log(boxedString.getValue());

const boxedNum: Box<number> = new Box(4);
console.log(boxedNum);
console.log(boxedNum.getValue());

const boxedBool: Box<boolean>  = new Box(true);
console.log(boxedBool.getValue());

console.log();

/*
Write a TypeScript program to implement a generic class named Stack<T> 
that can store and manage elements of different data types.
Your class should provide the following functionality:
Declare a private array named items to store stack elements.
Implement a push(item: T) method to add an element to the stack.
Implement a pop() method to remove and return the topmost element. 
    Return undefined if the stack is empty.
Implement a display() method to return all elements currently stored in the stack.
Create one stack for numbers and another stack for strings.
Insert elements into both stacks, display their contents, 
    and remove one element from the number stack.


*/


console.log();

// Default generic type
interface Container<T = string> {
    value: T;
}

const stringContainer : Container = {value: "someString"};
console.log(stringContainer.value);

const numberContainer: Container<number> = {value: 123};
console.log(numberContainer.value);
