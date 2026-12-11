const orderJSON = `{"orderId": 1042, "customer": {"name": "Ravi", "city": "Pune"},
  "items": [{"item": "Pen", "price": 20, "qty": 5},
            {"item": "Book", "price": 350, "qty": 2},
            {"item": "Bag", "price": 900, "qty": 1}]}`;

const order = JSON.parse(orderJSON);

// 1. Customer name and city
console.log(`Customer: ${order.customer.name}, ${order.customer.city}`);

// 2. Each item line: "Pen × 5 = ₹100"
const lines = order.items.map(
  (it) => `${it.item} x ${it.qty} = ₹${it.price * it.qty}`
);
lines.forEach((line) => console.log(line));

// 3. Order total with reduce()
const total = order.items.reduce((sum, it) => sum + it.price * it.qty, 0);
console.log(`Order total: ₹${total}`);

// 4. Add status and print formatted JSON
order.status = "PLACED";
console.log(JSON.stringify(order, null, 2));