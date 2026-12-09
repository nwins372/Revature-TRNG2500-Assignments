
// Base class
class Employee {
  constructor(name, id, salary) {
    this.name = name;
    this.id = id;
    this.salary = salary;
  }

  displayDetails() {
    console.log("Name:", this.name);
    console.log("ID:", this.id);
    console.log("Salary:", this.salary);
  }
}

// Derived class
class PermanentEmployee extends Employee {
  constructor(name, id, salary, bonus) {
    super(name, id, salary); // call parent constructor
    this.bonus = bonus;
  }

  // Override displayDetails()
  displayDetails() {
    console.log("Name:", this.name);
    console.log("ID:", this.id);
    console.log("Salary:", this.salary);
    console.log("Bonus:", this.bonus);
    console.log("Total Salary:", this.salary + this.bonus);
  }
}

// Create object of Employee
console.log("--- Employee ---");
const emp = new Employee("Bob Senior", 201, 30000);
emp.displayDetails();

// Create object of PermanentEmployee
console.log("--- Permanent Employee ---");
const permEmp = new PermanentEmployee("Bob Junior", 202, 45000, 8000);
permEmp.displayDetails();