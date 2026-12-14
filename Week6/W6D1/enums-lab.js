// Task 1
var Direction;
(function (Direction) {
    Direction[Direction["Up"] = 0] = "Up";
    Direction[Direction["Down"] = 1] = "Down";
    Direction[Direction["Left"] = 2] = "Left";
    Direction[Direction["Right"] = 3] = "Right";
})(Direction || (Direction = {}));
console.log(Direction.Up);
console.log(Direction.Down);
console.log(Direction.Left);
console.log(Direction.Right);
// Task 2
var Priority;
(function (Priority) {
    Priority[Priority["Low"] = 1] = "Low";
    Priority[Priority["Medium"] = 2] = "Medium";
    Priority[Priority["High"] = 3] = "High";
})(Priority || (Priority = {}));
var HttpStatus;
(function (HttpStatus) {
    HttpStatus[HttpStatus["OK"] = 200] = "OK";
    HttpStatus[HttpStatus["NotFound"] = 404] = "NotFound";
    HttpStatus[HttpStatus["ServerError"] = 500] = "ServerError";
})(HttpStatus || (HttpStatus = {}));
console.log(`${Priority.Low} ${Priority.Medium} ${Priority.High} | ${HttpStatus.NotFound}`);
// Task 3
console.log(`\n`);
console.log(Direction[2]);
const numberThree = 3;
console.log(Direction[numberThree]);
// Task 4
console.log();
function isUrgent(priority) {
    return priority >= Priority.High;
}
console.log(isUrgent(Priority.Low), isUrgent(Priority.High));
// Task 5
console.log("\nTask 5");
var OrderStatus;
(function (OrderStatus) {
    OrderStatus["Pending"] = "PENDING";
    OrderStatus["Shipped"] = "SHIPPED";
    OrderStatus["Delivered"] = "DELIVERED";
})(OrderStatus || (OrderStatus = {}));
let status = OrderStatus.Pending;
status = OrderStatus.Shipped;
console.log(status);
export {};
