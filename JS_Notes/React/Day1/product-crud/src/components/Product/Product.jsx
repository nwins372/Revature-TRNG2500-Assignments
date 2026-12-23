import {useState, useEffect} from "react";
import { deleteProductById, getAllProducts, getProductById, updateProduct } from "../../services/ProductService";
import "./Product.css";
function Product() {

    const [products, setProducts] = useState([]);

    const [product, setProduct] = useState({
        id: '',
        pName: '',
        price: ''
    });

    const loadProducts = async () => {
        try {
        const data = await getAllProducts();
        setProducts(data || []);
        } catch (error) {
            console.log(`Error fetching products: ${error}`);
        }
    }
/*
    useEffect(() => {}) After every render
    useEffect(() => {}, []) After initial render
    useEffect(() => {}, [id])   After initial render and whenever id changes
*/
    useEffect(() => {
        loadProducts();
    }, []);


    const handleEdit = async (id) => {
        // alert(`Edit Product Id ${id}`);
        try {
        const data = await getProductById(id);
        setProduct(data);
        } catch (error) {
            console.log(`Error in handleEdit: ${error}`);
        }
    }

    const handleUpdate = async (data) => {
        if(!product.id) {
            alert('Please select the product to be edited.');
            return;
        }

        await updateProduct(product.id, product);
        alert('Product updated succesfully');
        loadProducts();
        setProduct({ id: '', pName: '', price: '' });   // initial state used pname (lowercase n)

    }

    const handleDelete = async (id) => {
        //alert(`Delete Product Id ${id}`);
        console.log(`Deleting product id: ${id}`);
        // const deleteProducts = products.filter((p) => p.id !== id);
        await deleteProductById(id);
        alert("Product deleted succesfully.");
        loadProducts();
        
    }

    return (
        <div>
            <h2>Product List</h2>
            <table border="1" cellPadding="10">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Price</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                {products.map((p) => (
                    <tr key={p.id}>
                        <td>{p.id}</td>
                        <td>{p.pName}</td>
                        <td>{p.price}</td>
                        <td>
                            <button onClick={() => handleEdit(p.id)}>Edit</button>
                            <button onClick={() => handleDelete(p.id)}>Delete</button>
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>
                <div>
                <h3>Edit Product</h3>

                <input
                    type="text"
                    placeholder="Product Name"
                    value={product.pName}
                    onChange={(e) =>
                        setProduct({
                            ...product,
                            pName: e.target.value
                        })
                    }
                />

                <input
                    type="number"
                    placeholder="Price"
                    value={product.price}
                    onChange={(e) =>
                        setProduct({
                            ...product,
                            price: e.target.value
                        })
                    }
                />

                <button onClick={handleUpdate}>
                    Update Product
                </button>
            </div>

        </div>
    );
}

export default Product;