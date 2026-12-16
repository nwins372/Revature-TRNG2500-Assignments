interface UserInterface {
    id: number,
    name: string
} 

type UserType = {
    id: number,
    name: string
};

// Interface object shape and type if having the same structure
// are able to be assigned to each other interchangeably
const user1 : UserInterface = {id: 240, name: "Walter"};
const user2 : UserType = {id: 400, name: "Claire"};

const user3 : UserInterface = user2;
const user4: UserType = user1;

console.log(user1);
console.log(user2);
console.log(user3);
console.log(user4);

console.log("\nInterface and Type With Extends\n---");
interface Person {
    name: string;
}

interface Employee extends Person{
    id: number;

}

type PersonT = {
    name: string
};

type EmployeeT = {id: number} & PersonT;

const emp1 : Employee = {id: 99, name: "Emily"};
const emp2 : EmployeeT = {id: 71, name: "Tei"};

console.log();
console.log("Interface object: " + emp1);
console.log("Type Object: " + emp2);

// Can we extend interface with a type? Yes!

interface Manager extends PersonT {
    teams: string[];
}

const manager1 : Manager = {
    name: "Kasha", 
    teams:["Salvage", "Engineering"]
};

// Yes, you can
console.log("\nInterface Extending a Type\n----");
console.log(manager1);


// Only type can do this

// Only type can use union
type id = string | number;

const id1 : id  = "9837-M";
const id2 : id = 91222;

console.log("\nOnly Types can use union\n---");
console.log(id1);
console.log(id2);


// Literal union
type Status = "ACTIVE" | "INACTIVE" | "BANNED";

const status1 : Status = "ACTIVE";

// gives compilation error
// const status2 : Status = "NOT IN STATUS"

// any labels on these internal types are just for your own information
type Point = [x: number, y: number]; 
// any labels on these internal types are just for your own information


const source: Point = [0, 0];

console.log();
console.log(source[0]);


console.log(source[1]);


console.log("\nFunction Type\n---");
type Greeter = (name: string) => string;
const greet: Greeter = (name: string) => {
    return "Welcome, " + name;
};

console.log(greet("Marisa"));

console.log("\nRead-Only Interfaces\n---");

interface Order {
    readonly id: string;
    readonly createdAt: Date;
    status: "PENDING" | "SHIPPED" | "CANCELLED";
    notes?: string; // optional property
} 

const order1: Order = {
    id: "UM120012", 
    createdAt: new Date(2026, 12, 16),
    status: "PENDING",
    
}

console.log(order1);
order1.status = "SHIPPED";
order1.notes = "Checked";
// order1.id = 1;
console.log(order1);


console.log();
interface Settings {
    theme : "LIGHT" | "DARK";
    formSize: number;
}

const set1 : Settings = {
    theme: "DARK",
    formSize: 20
};

set1.formSize = 30;

console.log(set1);

// setting treated as read only within this function
// temporary readonly treatment
function printSetting(setting : Readonly<Settings>) : void {
   // read-only; gives error
    // setting.formSize = 99;
}
