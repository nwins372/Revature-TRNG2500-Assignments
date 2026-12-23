import './App.css';
import LoginStyling from './components/LoginStyling/LoginStyling';
import Welcome from './components/Welcome/Welcome';
import Login from "./components/Login/Login";
import Product from "./components/Product/Product";
import CounterIssue from "./components/CounterIssue/CounterIssue";
import CounterClass from './components/CounterClass/CounterClass';
import Counter from "./components/CounterState/CounterState";
import UseRefDemo from "./components/Ref/UseRefDemo";
function App() {
  return (
    <div className="App">
      <h2>Homepage</h2>
      {/* <Welcome />
      <LoginStyling></LoginStyling>
      <Login username="admin" password="whatever" meow="test"></Login>
      <Product></Product> */}
      {/* <CounterIssue></CounterIssue> */}
      {/* <CounterClass></CounterClass> */}
      {/* <Counter></Counter> */}
      <UseRefDemo></UseRefDemo>
    </div>
  );
}

export default App;