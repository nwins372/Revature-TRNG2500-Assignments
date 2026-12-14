export {};

// Task 1
enum Direction {
    Up,
    Down,
    Left, 
    Right
}
console.log(Direction.Up);
console.log(Direction.Down);
console.log(Direction.Left);
console.log(Direction.Right);


// Task 2
enum Priority {
    Low = 1,
    Medium,
    High
}

enum HttpStatus {
    OK = 200,
    NotFound = 404,
    ServerError = 500
}
console.log("\nTask 2");
console.log(`${Priority.Low} ${Priority.Medium} ${Priority.High} | ${HttpStatus.NotFound}`);

// Task 3
console.log(`\n`);
console.log(Direction[2]);
const numberThree = 3;
console.log(Direction[numberThree]);

// Task 4
console.log();
function isUrgent(priority: Priority): boolean {
  return priority >= Priority.High;
}
console.log(isUrgent(Priority.Low), isUrgent(Priority.High));

// Task 5
console.log("\nTask 5");
enum OrderStatus {
  Pending = "PENDING",
  Shipped = "SHIPPED",
  Delivered = "DELIVERED",
}
let status: OrderStatus = OrderStatus.Pending;
status = OrderStatus.Shipped;
console.log( status);

// Task 6 
function getMessage(s: OrderStatus): string {
  switch (s) {
    case OrderStatus.Pending:
      return "Your order is being prepared";
    case OrderStatus.Shipped:
      return "Your order is on the way";
    case OrderStatus.Delivered:
      return "Your order has arrived";
  }
}
console.log(getMessage(OrderStatus.Shipped));

// Task 7
console.log("\nTask7");
console.log(Object.values(OrderStatus));
console.log( Object.keys(Direction));
console.log(
  Object.keys(Direction).filter((key) => isNaN(Number(key)))
);

// Task 8
console.log("\nTask 8");
function toOrderStatus(input: string): OrderStatus | undefined {
    const values = Object.values(OrderStatus) as string[];
    if (values.includes(input)) {
        return input as OrderStatus;
    }
    return undefined;
    }
console.log(toOrderStatus("DELIVERED"));
console.log(toOrderStatus("LOST"));