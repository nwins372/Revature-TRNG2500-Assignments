interface EmployeeThree {
    id: number;
    name: string;
    salary: number;
    department: string;
}
const emp3 : EmployeeThree = {id: 5, name: "Jason", salary: 303299, department: "Security"};
console.log(emp3);
type PickedEmployee = Pick<Employee, "id"|"name">;

// Cannot add an additional property like salary
const emp2 : PickedEmployee = {id: 300, name: "Michael"};

console.log(emp2);
