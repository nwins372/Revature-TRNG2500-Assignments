interface Employee {
    id: number;
    name: string;
    salary: number;
    department: string;
}

const emp4 : Readonly<Employee> = 
    {id: 500, name: "Loomis", salary: 200000, department: "Theater"};

console.log(emp4.name);
console.log(emp4.id);
console.log(emp4.salary);
console.log(emp4.department);

// cannot change values after instantiation, will give error