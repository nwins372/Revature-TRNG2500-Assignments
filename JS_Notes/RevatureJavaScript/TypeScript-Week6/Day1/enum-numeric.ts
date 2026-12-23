enum Roles {
    Admin,
    Manager,
    QA,
    Developer,
    User
}

console.log(Roles.Admin);
console.log(Roles.Manager);
console.log(Roles.Developer);

enum HTTPSStatusCode {
    OK = 200, 
    NotFound = 404,
    Server = 500,
}

console.log(HTTPSStatusCode.OK);
console.log(HTTPSStatusCode.NotFound);
console.log(HTTPSStatusCode.Server);

console.log(Roles);
console.log();

let myRole : Roles = Roles.Developer;
console.log(myRole);

function CanDeploy(role : Roles) {
    return role <= Roles.Manager;
}
console.log("===============================");
console.log(CanDeploy(Roles.Admin));
