type EmployeeName = string | null | undefined;
type RealEmployeeName = NonNullable<EmployeeName>;

let name1 : RealEmployeeName = "Jane";


// Error
// let name2 : RealEmployeeName = null;
// let name3: RealEmployeeName = undefined;

interface Employee4 {
    id: number;
    name: string | null;
    salary: number | null | undefined;
    department: string;
}

type ValidEmployee = {
    id : number;
    name : NonNullable<Employee["name"]>;
    salary: NonNullable<Employee["salary"]>;
    department: string;
};

let emp6 : ValidEmployee = {id: 12, name: "Jotchua", salary: 260000, department: "Music"};
console.log(emp6);

// Errors Null and Undefined not assignable to these values
/*
let emp7: ValidEmployee = 
{id: 24, name: null, salary: null, department: "Research"};
*/