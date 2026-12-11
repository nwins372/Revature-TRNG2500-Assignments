const output = document.getElementById("output");
const getBtn = document.getElementById("getBtn");
const postIdInput = document.getElementById("postId");

getBtn.addEventListener("click", () => {
  const id = postIdInput.value;
  output.textContent = "Loading...";
  getPost(id)
    .then((post) => {
      // Display title and body
      output.textContent = "";
      const title = document.createElement("h2");
      title.textContent = post.title;
      const body = document.createElement("p");
      body.textContent = post.body;
      output.appendChild(title);
      output.appendChild(body);
    })
    .catch((err) => {
      output.textContent = `Post not found (${err.message})`;
    });
});

function getPost(id) {
  return fetch(`https://jsonplaceholder.typicode.com/posts/${id}`).then((res) => {
    if (!res.ok) {
      // 404 here for ID 999
      throw new Error(`Post not found (${res.status})`);
    }
    return res.json();
  });
}

/*
WHY fetch() DOES NOT REJECT ON A 404 BY ITSELF:
fetch() only rejects on NETWORK failures (e.g., DNS error, no connection,
CORS block). An HTTP 404 is still a valid, completed HTTP response, so the
promise RESOLVES with a Response object whose res.ok is false and
res.status is 404. That is why we must check res.ok manually and throw our
own Error to route it into .catch().
*/