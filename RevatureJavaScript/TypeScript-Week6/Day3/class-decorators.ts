function EmployeeInfo(constructor: Function) {
    console.log("Employee class Decorator has been executed");
    console.log("Class Name: " + constructor.name);
    console.log("Employee class has been registered.");
}

function ExecutionLogger(
    originalMethod: any, 
    context: ClassMemberDecoratorContext) {
        return function (this : any, ...args: any[]) {
            console.log("Method decorator executed.");
            console.log("Method name: " + String(context.name));
            console.log("Argument count: " + args.length);
            console.log("Arguments received: " + args); 
            const result = originalMethod.call(this, ...args);
            return result;
        }
}

@EmployeeInfo
class Employee {
    id: number;
    name: string;
    department: string;

    constructor(id: number, name: string, department: string) {
        this.id = id;
        this.name = name;
        this.department = department;
    }
    
    @ExecutionLogger
    displayDetails() {
        console.log(`ID: ${this.id}  || Name: ${this.name} || Department: ${this.department}`);
    }

    @ExecutionLogger
    changeDepartment(newDepartment: string) {
        this.department = newDepartment;
    }
}

const emp1 : Employee = new Employee(272, "Ari", "Management");
console.log();
emp1.displayDetails();

console.log();
emp1.changeDepartment("Administration");


