import './App.css';
import LoginStyling from './components/LoginStyling/LoginStyling';
import Welcome from './components/Welcome/Welcome';
import Login from "./components/Login/Login";
import Product from "./components/Product/Product";

function App() {
  return (
    <div className="App">
      <h2>Homepage</h2>
      <Welcome />
      <LoginStyling></LoginStyling>
      <Login username="admin" password="whatever" meow="test"></Login>
      <Product></Product>
    </div>
  );
}

export default App;