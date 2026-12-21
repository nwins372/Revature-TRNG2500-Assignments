interface Employee {
    id: number;
    name: string;
    salary: number;
    department: string;
};

type EmployeeKey = keyof Employee;
let key1 : EmployeeKey = "id";
let key2 : EmployeeKey = "name";
let key3 : EmployeeKey = "salary";
let key4 : EmployeeKey = "department";

console.log(key1,key2,key3,key4);

function displayEmployeeProperty(key: keyof Employee): void {
    console.log(key);
}

displayEmployeeProperty("name");
displayEmployeeProperty("salary");
displayEmployeeProperty("department");

// error
//displayEmployeeProperty("idd");
