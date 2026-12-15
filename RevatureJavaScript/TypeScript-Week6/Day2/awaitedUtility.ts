// Awaited Utility extracts the resolved value type from a promise

function getEmployeeName2() : Promise<String>{
    return Promise.resolve("Jace");
}

type EmployeeName3 = Awaited<ReturnType<typeof getEmployeeName2>>;

let name9: EmployeeName = "Lily";

console.log(name9);
console.log(typeof name9);