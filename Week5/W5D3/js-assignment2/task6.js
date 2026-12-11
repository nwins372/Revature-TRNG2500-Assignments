const result = document.getElementById("result");
const loadBtn = document.getElementById("loadBtn");

loadBtn.addEventListener("click", loadUsers);

function loadUsers() {
  result.textContent = "Loading..."; // show loading state

  fetch("https://jsonplaceholder.typicode.com/users")
    .then((res) => {
      if (!res.ok) {
        throw new Error(`HTTP error: ${res.status}`);
      }
      return res.json();
    })
    .then((users) => {
      result.textContent = ""; // clear loading message
      users.forEach((user) => {
        const card = document.createElement("div");
        card.className = "card";

        const name = document.createElement("h3");
        name.textContent = user.name;

        const email = document.createElement("p");
        email.textContent = user.email;

        const city = document.createElement("p");
        city.textContent = user.address.city;

        card.appendChild(name);
        card.appendChild(email);
        card.appendChild(city);
        result.appendChild(card);
      });
    })
    .catch((err) => {
      result.textContent = `Error: ${err.message}`;
    });
}