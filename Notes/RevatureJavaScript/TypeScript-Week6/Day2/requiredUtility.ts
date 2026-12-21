interface EmployeeDupe {
    id? : number;
    name?: string;
    salary?: number;
    department?: string;
}

type CompleteEmployee = Required<EmployeeDupe>;

const employee23 : CompleteEmployee = {
    id: 1001, 
    name: "R", 
    salary: 400000, 
    department: "Security"
};

// if you remove a property, there will be an error
// Required means all properties are required

console.log(employee23);