function login(username) {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      if (!username) {
        reject(new Error("Username cannot be empty"));
      } else {
        resolve({ id: 1, name: username });
      }
    }, 500);
  });
}

function getCart(user) {
  return new Promise((resolve) => {
    setTimeout(() => {
      // Fake cart for the user
      resolve([
        { item: "Pen", price: 20, qty: 2 },
        { item: "Book", price: 350, qty: 1 },
      ]);
    }, 500);
  });
}

function placeOrder(cart) {
  return new Promise((resolve) => {
    setTimeout(() => {
      const total = cart.reduce((sum, it) => sum + it.price * it.qty, 0);
      resolve(`Order placed: ${cart.length} item type(s), total ₹${total}`);
    }, 500);
  });
}

function checkout(username) {
  login(username)
    .then((user) => {
      console.log("Logged in:", user);
      return getCart(user);
    })
    .then((cart) => {
      console.log("Cart:", cart);
      return placeOrder(cart);
    })
    .then((receipt) => console.log(receipt))
    .catch((err) => console.log("Checkout failed:", err.message));
}

// Valid username — full flow runs
checkout("winston");

// Empty username — login rejects, getCart and placeOrder are SKIPPED,
// and the single .catch() at the end handles the error.
checkout("");