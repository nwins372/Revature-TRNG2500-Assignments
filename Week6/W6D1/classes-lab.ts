export {};

// T1
class Book {
    title: string;
    author: string;

    constructor(title: string, author: string) {
        this.title = title;
        this.author = author;
    }

    getInfo(): string {
        return `${this.title} by ${this.author}`;
    }
}

const book = new Book("TypeScript Basics", "Asha");

console.log("1.", book.getInfo());


// T2
class LibraryMember {
    readonly memberId: string;
    private borrowedCount: number = 0;

    constructor(memberId: string) {
        this.memberId = memberId;
    }

    borrow(): void {
        if (this.borrowedCount >= 3) {
            console.log("2. Limit reached: you can borrow only 3 books");
            return;
        }

        this.borrowedCount++;
    }

    getBorrowedCount(): number {
        return this.borrowedCount;
    }
}

const member = new LibraryMember("M-101");

member.borrow();
member.borrow();
member.borrow();
member.borrow();

console.log("2.", member.memberId, "has borrowed", member.getBorrowedCount());


// T3
class Laptop {
    constructor(
        public brand: string,
        private price: number
    ) {}

    priceAfterDiscount(percent: number): number {
        return this.price - (this.price * percent / 100);
    }
}

const laptop = new Laptop("Dell", 50000);

console.log(
    "3.",
    laptop.brand,
    "after 10% discount:",
    laptop.priceAfterDiscount(10)
);

// T4
class Result {
    private _score : number = 0;

    set_score(value : number) : void {
        if (value < 0 || value > 100) {
            console.log(`4. Invalid Score: ${value}`);
            return;
        }
        else {
            this._score = value;
        }
    }
        get grade(): string {
        if (this._score >= 90) return "A";
        if (this._score >= 75) return "B";
        if (this._score >= 50) return "C";

        return "F";
    }
}
const result = new Result();

result.set_score(120);
result.set_score(82);
console.log("4. Grade:", result.grade);


// T5
class IdGenerator {
    static nextId: number = 1;

    static generate(): string {
        return `EMP-${this.nextId++}`;
    }
}

console.log(
    "5.",
    IdGenerator.generate(),
    IdGenerator.generate(),
    IdGenerator.generate()
);

// T6
class Employee {
    constructor(
        public name: string,
        public salary: number
    ) {}

    describe(): string {
        return `${this.name} earns ₹${this.salary}`;
    }
}

class Manager extends Employee {
    constructor(
        name: string,
        salary: number,
        public teamSize: number
    ) {
        super(name, salary);
    }

    override describe(): string {
        return `${super.describe()} and manages ${this.teamSize} people`;
    }
}

const employee = new Employee("Ravi", 40000);
const manager = new Manager("Meera", 90000, 5);

console.log("6.", employee.describe());
console.log("6.", manager.describe());

// T7
abstract class Vehicle {
    constructor(public name: string) {}
    abstract wheels() : number;
    info(): string {
        return `7. ${this.name} has ${this.wheels()} wheels`;
    }
}

class Car extends Vehicle {
    wheels() : number {
        return 4;
    }
}

class Bike extends Vehicle {
    wheels(): number {
        return 2;
    }
}
const vehicles: Vehicle[] = [
    new Car("Swift"),
    new Car("Pulsar")
];

vehicles.forEach(vehicle => console.log(vehicle.info()));

//T8
 interface Payable {
    pay(amount: number) : string;
 }

class UpiPayment implements Payable {
    constructor(public upiId: string) {}

    pay(amount: number): string {
        return `Paid ₹${amount} using UPI (${this.upiId})`;
    }
}

class CardPayment implements Payable {
    constructor(public lastFourDigits: string) {}

    pay(amount: number): string {
        return `Paid ₹${amount} using card ending ${this.lastFourDigits}`;
    }
}

const payments: Payable[] = [
    new UpiPayment("asha@okbank"),
    new CardPayment("4321")
];

payments.forEach(payment => console.log(`8. ${payment.pay(500)}`));

/*
Difference between an abstract class and an interface:

1. Abstract classes can contain both implemented methods
   (real code) and abstract methods that subclasses must implement.

2. Interfaces define a contract that a class must follow.
   They describe the required properties and methods.

3. A class can extend only ONE class (including an abstract class).

4. A class can implement MULTIPLE interfaces.

5. Abstract classes can also contain constructors and instance fields,
   while interfaces do not create objects or provide method implementations.
*/