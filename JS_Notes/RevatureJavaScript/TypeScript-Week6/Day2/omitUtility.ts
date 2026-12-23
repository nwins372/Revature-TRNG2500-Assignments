interface Employee {
    id: number;
    name: string;
    salary: number;
    department: string;
}

type OmittedEmployee = Omit<Employee, "department">;

// if you specify department, gives error
const emp5 : OmittedEmployee = {id: 900, name: "Kira", salary: 930000};

console.log(emp5);