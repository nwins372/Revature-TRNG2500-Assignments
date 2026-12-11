// Send a POST request to create a new post
fetch("https://jsonplaceholder.typicode.com/posts", {
  method: "POST",
  headers: {
    "Content-Type": "application/json", // tell the server we're sending JSON
  },
  body: JSON.stringify({
    title: "My First Post",
    body: "This is the body of the post created via the Fetch API.",
    userId: 1,
  }),
})
  .then((res) => {
    if (!res.ok) {
      throw new Error(`HTTP error: ${res.status}`);
    }
    console.log("Status:", res.status);
    return res.json(); // parse the JSON the server sends back
  })
  .then((data) => {
    console.log("Server response:");
    console.log(JSON.stringify(data, null, 2));
    console.log("Assigned id:", data.id);
  })
  .catch((err) => {
    console.log("Error:", err.message);
  });

/*
STATUS CODE EXPLANATION:
201 = "Created". It means the request succeeded AND a new resource was
created on the server as a result. The server typically also returns a
Location header pointing to the new resource.

Note: jsonplaceholder.typicode.com always returns 201 for POST /posts and
assigns a fake id (usually 101) — it does not actually persist anything.
*/