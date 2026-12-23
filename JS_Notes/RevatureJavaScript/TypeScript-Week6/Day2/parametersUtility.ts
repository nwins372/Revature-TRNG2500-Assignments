// Parameters<T> extracts the parameters of a function, returns a tuple

function employeeDetails
    (id: number, name: string, salary: number, department: string) : void {
        console.log(`ID: ${id} | NAME: ${name} | SALARY ${salary} | DEPARTMENT: ${department}`)

}

type EmployeeParameter = Parameters<typeof employeeDetails>;

let empParam : EmployeeParameter = [99, "Emily", 240000, "Administrator"];
console.log(empParam);