const dashboard = document.getElementById("dashboard");
const showBtn = document.getElementById("showBtn");
const userIdInput = document.getElementById("userId");

showBtn.addEventListener("click", () => {
  const id = userIdInput.value;
  showDashboard(id);
});

async function showDashboard(id) {
  dashboard.textContent = "Loading...";

  const userUrl  = `https://jsonplaceholder.typicode.com/users/${id}`;
  const postsUrl = `https://jsonplaceholder.typicode.com/posts?userId=${id}`;
  const todosUrl = `https://jsonplaceholder.typicode.com/todos?userId=${id}`;

  try {
    // Parallel requests
    console.time("Promise.all");
    const [userRes, postsRes, todosRes] = await Promise.all([
      fetch(userUrl),
      fetch(postsUrl),
      fetch(todosUrl),
    ]);
    console.timeEnd("Promise.all");

    if (!userRes.ok || !postsRes.ok || !todosRes.ok) {
      throw new Error(
        `Request failed (statuses: ${userRes.status}, ${postsRes.status}, ${todosRes.status})`
      );
    }

    const [user, posts, todos] = await Promise.all([
      userRes.json(),
      postsRes.json(),
      todosRes.json(),
    ]);

    // Sequential requests for comparison
    console.time("Sequential");
    const u2 = await (await fetch(userUrl)).json();
    const p2 = await (await fetch(postsUrl)).json();
    const t2 = await (await fetch(todosUrl)).json();
    console.timeEnd("Sequential");

    render(user, posts, todos);
  } catch (err) {
    dashboard.textContent = `Error: ${err.message}`;
  }
}

function render(user, posts, todos) {
  dashboard.textContent = "";

  const name = document.createElement("h2");
  name.textContent = user.name;

  const company = document.createElement("p");
  company.textContent = `Company: ${user.company.name}`;

  const postCount = document.createElement("p");
  postCount.textContent = `Posts: ${posts.length}`;

  const list = document.createElement("ul");
  posts.slice(0, 3).forEach((p) => {
    const li = document.createElement("li");
    li.textContent = p.title;
    list.appendChild(li);
  });

  const done = todos.filter((t) => t.completed).length;
  const todoInfo = document.createElement("p");
  todoInfo.textContent = `Todos: ${done} of ${todos.length} completed`;

  dashboard.appendChild(name);
  dashboard.appendChild(company);
  dashboard.appendChild(postCount);
  dashboard.appendChild(list);
  dashboard.appendChild(todoInfo);
}

/*
TIMING COMPARISON (Promise.all vs sequential):
Promise.all fires all three requests at the same time and resolves when the
slowest finishes — roughly max(t1, t2, t3).
The sequential version waits for each request to finish before starting the
next, so it takes roughly t1 + t2 + t3.
On a typical connection the Promise.all run is around 1/2 to 1/3 of the
sequential time (e.g. ~150–300 ms vs ~400–800 ms). Exact numbers vary with
network latency, but Promise.all is consistently faster because the requests
overlap instead of queuing.
*/