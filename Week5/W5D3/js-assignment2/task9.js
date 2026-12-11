const output = document.getElementById("output");
const getBtn = document.getElementById("getBtn");
const seqBtn = document.getElementById("seqBtn");
const postIdInput = document.getElementById("postId");

getBtn.addEventListener("click", async () => {
  output.textContent = "Loading...";
  try {
    const post = await getPostAsync(postIdInput.value);
    output.textContent = "";
    const title = document.createElement("h2");
    title.textContent = post.title;
    const body = document.createElement("p");
    body.textContent = post.body;
    output.appendChild(title);
    output.appendChild(body);
  } catch (err) {
    output.textContent = `Post not found (${err.message})`;
  } finally {
    // finally always runs; here we ensure the loading state is cleared
    // (output has already been replaced above, but this is the "hide Loading"
    //  step required by the task)
    if (output.textContent === "Loading...") {
      output.textContent = "";
    }
  }
});

seqBtn.addEventListener("click", loadFirstThree);

async function getPostAsync(id) {
  const res = await fetch(`https://jsonplaceholder.typicode.com/posts/${id}`);
  if (!res.ok) {
    throw new Error(`Post not found (${res.status})`);
  }
  return res.json();
}

// Load posts 1, 2 and 3 one after another with await in a for...of loop
async function loadFirstThree() {
  output.textContent = "Loading...";
  try {
    for (const id of [1, 2, 3]) {
      const post = await getPostAsync(id); // waits before next iteration
      console.log(`Post ${id}: ${post.title}`);
    }
    output.textContent = "Done — see console for titles.";
  } catch (err) {
    output.textContent = `Error: ${err.message}`;
  } finally {
    console.log("Sequential loading finished");
  }
}