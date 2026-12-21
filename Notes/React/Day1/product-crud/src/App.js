import logo from './logo.svg';
import './App.css';
import Home from "./components/Home/Home";
import Product from "./components/Product/Product";
import { BrowserRouter, Routes, Route, Link } from 'react-router-dom';

function App() {
  return (
    <div>
      <BrowserRouter>
          <nav>
               <Link to="/">Home</Link> |
               <Link to="/products">Product List</Link>
              <Routes>
                <Route path="/" element={<Home />} />
                <Route path="/" element={<Product />} />

              </Routes>
              </nav>

      </BrowserRouter>
    </div>
  );
}

// 1. Install react-router-dom
// 2. Add router imports
// 3. Wrap in browser router
// 4. Set up routes

export default App;
