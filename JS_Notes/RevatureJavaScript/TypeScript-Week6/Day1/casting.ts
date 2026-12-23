const input : unknown = "Hello";
const len = (input as string).length;

console.log(len);
console.log(typeof input);
console.log(typeof len);

const temp : unknown = 40;
const num = temp as number;
console.log(typeof num);

console.log();
const numOfTemp = Number(temp);
console.log(numOfTemp);

function shout(value : unknown) : string {
    if (typeof value === "string") return value.toUpperCase();
    else return "Not a string";
}

console.log(shout(temp));
console.log(shout(numOfTemp));
console.log(shout("test"));

console.log();
const age = 25;
const newAge = age as unknown as string;
console.log(age);
console.log(newAge);
console.log(typeof newAge);
console.log(typeof age);

console.log();

interface User {
    name: string, 
    email: string
}
const json = '{"name" : "Brett", "email" : "brett@email.com"}';
const user = JSON.parse(json) as User;

console.log(typeof user);
console.log(user.name);
console.log(user.email);