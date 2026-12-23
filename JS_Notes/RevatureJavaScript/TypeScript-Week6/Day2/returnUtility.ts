// Retrieve return type of a function

function getEmployeeName(): string {
    return "AnyName";
}

type EmployeeName2 = ReturnType<typeof getEmployeeName>;
console.log(typeof getEmployeeName);

let name8: EmployeeName2 = "Gordon";

console.log(typeof name8);


function getSalary() : number {
    return 999999;
}

type Salary = ReturnType<typeof getSalary>;
console.log(typeof getSalary);

let salary1 : Salary = 492910201;
console.log(typeof salary1);