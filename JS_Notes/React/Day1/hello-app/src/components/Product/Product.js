import "./Product.css";

const items = [
    {pCode: 1, pName: "Eggs" },
    {pCode: 2, pName: "Laptop"},
    {pCode: 3, pName: "Sandwich"}
];

const Product = () => {
    return (
        <div className="product" data-testid="Product">
            <h2 className="product-title">Product List</h2>
            <ul className="product-list">
                {/* Conditional formatting*/}
            {items.map((item) => (
                
                // iterating list item, uniquely ID'd by key item.pCode
                    <li key={item.pCode} className={
                        // conditional formatting
                            item.pName.toUpperCase().startsWith('S')
                                ? 'product-item highlight'
                                : 'product-item'
                        }>
                            {item.pName}
                    </li>

            ))}
            </ul>
        </div>
    );
}

export default Product;