import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { createProduct } from "../../services/ProductService";

function ProductAdd() {
    const navigate = useNavigate();
    const [product, setProduct] = useState({ pName: "", price: "" });

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            await createProduct({ ...product, price: Number(product.price) });
            alert("Product added successfully");
            navigate("/products");   
        } catch (error) {
            console.log(`Error creating product: ${error}`);
        }
    };

    return (
        <div>
            <h2>Add New Product</h2>
            <form onSubmit={handleSubmit}>
                <input
                    type="text"
                    placeholder="Product Name"
                    value={product.pName}
                    onChange={(e) => setProduct({ ...product, pName: e.target.value })}
                    required
                />
                <input
                    type="number"
                    placeholder="Price"
                    value={product.price}
                    onChange={(e) => setProduct({ ...product, price: e.target.value })}
                    required
                />
                <button type="submit">Save Product</button>
            </form>
        </div>
    );
}

export default ProductAdd;