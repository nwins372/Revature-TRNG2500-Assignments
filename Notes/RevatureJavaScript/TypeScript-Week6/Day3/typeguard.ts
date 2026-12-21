// Run-time type check that TypeScript understands

// Case 1 : === typeguard
function formatValue(value: string | number): string | number {
    if (typeof value === "string") {
        return value.toUpperCase();
    }
    else {
        return value.toFixed(2);
    }
}

console.log(formatValue("sega"));
console.log(formatValue(1971.32312321));

console.log();

function describeError(error: unknown) : string{
    if(error instanceof TypeError) {
        return `TypeError: ${error.message}`;
    } if (error instanceof Error) {
        return "Error: " + error.message;
    } else {
        return "Mystery";
    }
 }

 console.log( describeError(new TypeError("Wrong Type")) );
 console.log ( describeError(new Error("No good")));
 console.log ( describeError("not error"));

 function formatDate(input: Date | string): string {
    if(input instanceof Date) {
        return input.toDateString();
    } else {
        return input;
    }
 }

 let newDate : Date = new Date(Date.now());

 console.log( formatDate(newDate));
 console.log(formatDate(new Date(2026, 11, 16)))
 console.log(formatDate("Hi"));

 console.log();
 type Fish = {name : string,

    swim: () => string

 };

 type Bird = {
    name: string,
    fly: () => string
 };

 function move(animal : Bird | Fish) : string {
    // in type guard

    if ("swim" in animal) {
        return animal.swim();
    } else if ("fly" in animal) {
        return animal.fly();
    }
    else {
        return "Never seen that animal before";
    }
 } 
 
 console.log( move({
    name : "Red Snapper", 
    swim: () => {
    return "Swish";
 }}) );

  console.log( move({
    name : "Heron", 
    fly: () => {
    return "Woosh Woosh";
 }}) );

 console.log();
 // Truthiness
 function greet(name : string | undefined): string {
    if(name) {
        return "Hello " + name;
    } else {
        return "Hello Guest";
    }
 }
 // empty string treated as falsy

 console.log(greet("Meow"));
 console.log(greet(undefined));
 console.log(greet(""));

 console.log(`\nFalsy test`);

 function showCount(count : number | undefined): string {
    if (count) {
        return `${count}`;
    } else {
        return "No count";
    }
 }

 console.log(showCount(undefined));
 console.log(showCount(20))

 // Array.isArray

 function toList(input: string | string[]) : string[] {
    if(Array.isArray(input)) {
        return input;
    } else {
        return [input];
    }
 }
console.log();
 console.log(toList("Plank"));
 console.log(toList(["array", "as", "a", "parameter"]));

 console.log();
 // returns number. Represents not a specific number 
 console.log(typeof NaN);
 console.log(typeof (0/0));
 console.log(3/0);

//  console.log(9 / "hello");
console.log(Number("hello"));
