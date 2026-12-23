import {useState} from "react";

function Product() {

    const items = [
        {id: 1, pName: "Laptop", price: 800},
        {id: 2, pName: "Phone", price: 700 },
        {id: 3, pName: "Headphones", price: 500 },
        {id: 4, pName: "Sandwich", price: 10}
    ];

    const [products, setProducts] = useState(items);

    const handleEdit = (id) => {
        alert(`Edit Product Id ${id}`);
    }

    const handleDelete = (id) => {
        //alert(`Delete Product Id ${id}`);
        const deleteProducts = products.filter((p) => p.id !== id);
        console.log(deleteProducts);
        setProducts(deleteProducts);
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
        </div>
    );
}

export default Product;