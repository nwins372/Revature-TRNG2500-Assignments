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

class Stack<T> {
    private items: T[] = [];

    push(item: T): void {
        this.items.push(item);
    }

    pop(): T | undefined {
        if (this.items.length == 0) {
            return undefined;
        } else {
            return this.items.pop();
        }
        
    }

    display(): T[] {
        return this.items;
    }
}

const numberStack = new Stack<number>();
numberStack.push(10);
numberStack.push(20);
numberStack.push(30);

console.log(numberStack.display());


