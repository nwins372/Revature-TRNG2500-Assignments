class person {
    name : string = "";
    age : number = 0;

    displayDetails : Function = () => {
        console.log(this.name);
    }
}

let myPerson : person = new person();
myPerson.name = "Alice";
myPerson.age = 30;

console.log(myPerson);
console.log("Name: ", myPerson.name, "Age: ", myPerson.age);

myPerson.name = "Charlie";
myPerson.age = 35;
// myPerson.phoneNumber = 1234567890;

console.log("Name: ", myPerson.name, "Age: ", myPerson.age);
// console.log(myPerson[age]);

myPerson.displayDetails();

//Defining object type explicitly
let product : {
    productId : number;
    productName : string;
    price : number
} = {
    productId: 100,
    productName: "eggs",
    price: 5
};

console.log(product);