const stock = { pen: 10, book: 3, bag: 0 };

function checkStock(item, qty) {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      const available = stock[item] ?? 0;
      if (available >= qty) {
        resolve(`${qty} ${item}(s) available`);
      } else {
        reject(new Error(`Out of stock: ${item}`));
      }
    }, 1000);
  });
}

console.log("Checking stock...");

checkStock("pen", 5)
  .then((msg) => console.log(msg))
  .catch((err) => console.log(err.message))
  .finally(() => console.log("Stock check complete"));

checkStock("book", 5)
  .then((msg) => console.log(msg))
  .catch((err) => console.log(err.message))
  .finally(() => console.log("Stock check complete"));

checkStock("bag", 1)
  .then((msg) => console.log(msg))
  .catch((err) => console.log(err.message))
  .finally(() => console.log("Stock check complete"));

/*
ORDER OF MESSAGES:
1. "Checking stock..." prints FIRST because it is synchronous — it runs
   immediately, before any timer callbacks.
2. The three .then/.catch/.finally handlers print about 1 second LATER,
   after the setTimeout callbacks fire. The promise callbacks are queued as
   microtasks when the timers resolve, so they run after the current
   synchronous code finishes.
Result: "Checking stock..." → then the results ("5 pen(s) available",
"Out of stock: book", "Out of stock: bag") each followed by
"Stock check complete".
*/