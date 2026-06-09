// Getting the form from HTML.
var productForm = document.getElementById("productForm");

// Getting the product list from HTML.
var productList = document.getElementById("productList");

// Getting the total value paragraph from HTML.
var totalValueText = document.getElementById("totalValue");

var errorMessage =
    document.getElementById("errorMessage");

// This array stores products on the frontend page.
var products = [];

// This variable is used to give a simple ID to each frontend product.
var productId = 1;

window.onload = loadProducts;

// Event listener runs when user clicks Add Product button.
productForm.addEventListener("submit", function(event) {
    // This stops page refresh after form submit.
    event.preventDefault();

    // Taking values from input boxes.
    var productName = document.getElementById("productName").value;
    var quantity = parseInt(document.getElementById("quantity").value);
    var price = parseFloat(document.getElementById("price").value);

if (productName.trim() === "") {
    errorMessage.textContent =
        "Product Name is required.";
    return;
}

if (isNaN(quantity) || quantity <= 0) {
    errorMessage.textContent =
        "Quantity must be greater than 0.";
    return;
}

if (isNaN(price) || price <= 0) {
    errorMessage.textContent =
        "Price must be greater than 0.";
    return;
}

// Clear error if validation passes
errorMessage.textContent = "";

    // Creating a simple product object.
    var product = {
        id: productId,
        name: productName,
        quantity: quantity,
        price: price
    };

    // Adding product object into products array.
    products.push(product);

    // Increasing product ID for next product.
    productId++;

    // Showing updated product list on page.
    showProducts();

    // Clearing form input boxes.
    productForm.reset();
});

function loadProducts() {

    fetch("products")

        .then(response => response.json())

        .then(data => {

            console.log("Products Loaded");

            console.log(data);

        })

        .catch(error => {

            console.log(error);

        });
}

// This function displays products on the web page.
function showProducts() {
    // Clear old list before showing new list.
    productList.innerHTML = "";

    var totalValue = 0;

    // Loop runs for every product in the products array.
    for (var i = 0; i < products.length; i++) {
        var product = products[i];

        // Calculating total inventory value.
        totalValue = totalValue + (product.quantity * product.price);

        // Creating li tag using DOM.
        var listItem = document.createElement("li");

        // Adding product text inside li tag.
        listItem.textContent = product.id + ". " + product.name
            + " | Quantity: " + product.quantity
            + " | Price: Rs. " + product.price;

        // Adding li tag into ul tag.
        productList.appendChild(listItem);
    }

    // Showing total value on the page.
    totalValueText.textContent = "Total Inventory Value: Rs. " + totalValue.toFixed(2);
}
