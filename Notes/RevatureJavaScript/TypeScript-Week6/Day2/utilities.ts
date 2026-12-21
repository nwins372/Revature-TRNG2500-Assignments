interface Employee {
    id: number;
    name: string;
    salary: number;
    department: string;
}

const emp1 : Employee  = {id: 101, name: "Alice", salary: 9999999, department: "Fashion"};

console.log(emp1);

function updateEmployee(update : Partial<Employee>): Employee {
    return {...emp1, ...update};
}

const updatedEmployee1 = updateEmployee({salary: 444444});
console.log(updatedEmployee1);

console.log();
const updateEmp1 = updateEmployee({name: "Marisa", department: "Engineering"});
console.log(updateEmp1);