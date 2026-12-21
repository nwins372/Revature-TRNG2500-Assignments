let myPromise = new Promise(function(resolve, reject) {
    let payment = true;
    if (payment) {
        resolve("Payment succesful");
    } else {
        reject("Payment failed");
    }
});

myPromise.
    then(function(result) {
        console.log(result);
    })
    .catch(function(error) {
        console.log(error);
    })

console.log("Payment in process");

