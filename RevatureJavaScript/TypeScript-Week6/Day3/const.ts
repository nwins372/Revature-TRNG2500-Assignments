let applicationStatus = "ACTIVE";
console.log(typeof applicationStatus);
applicationStatus = "DENIED";

console.log(applicationStatus);

const env = "prod";
console.log(env);
console.log(typeof env);

console.log();
const config = {
    env : "prod",
    retrace : 5
} as const;

console.log(typeof config);
console.log(config);


// error: cannot assign to readonly property
// need to add as const to make the key-values unchangeable
// config.env = "dev";

console.log(typeof config.env);

console.log();

// as const will switch off the default behavior of widening
// does not allow you to change value of a key