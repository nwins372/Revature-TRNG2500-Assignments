import axios from 'axios';

const API_URL = 'http://localhost:3001';

export const getAllProducts = async () => {
    const res = await axios.get(`${API_URL}/products`);
    return res.data;
};

export const getProductById = async (id) => {
    const res = await axios.get(`${API_URL}/products/${id}`);
    return res.data;
};

export const deleteProductById = async (id) => {
    console.log(`Delete called`);
    await axios.delete(`${API_URL}/products/${id}`);
}

export const updateProduct = async(id, updatedProduct) => {
    console.log(`Updating product ID ${id}, Product: ${JSON.stringify(updatedProduct)}`);
    return axios.put(`${API_URL}/products/${id}`, updatedProduct);
}

export const createProduct = async (product) => {
    console.log("Creating Product: " + JSON.stringify(product));
    return await axios.post(`${API_URL}/products`, product);
};