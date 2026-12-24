import './App.css';
import LoginStyling from './components/LoginStyling/LoginStyling';
import Welcome from './components/Welcome/Welcome';
import Login from "./components/Login/Login";
import Product from "./components/Product/Product";
import CounterIssue from "./components/CounterIssue/CounterIssue";
import CounterClass from './components/CounterClass/CounterClass';
import Counter from "./components/CounterState/CounterState";
import UseRefDemo from "./components/Ref/UseRefDemo";
import AppHoc from "./components/HOCStudent/AppHOC";
import withInterestCalculator from './components/Calculator/withInterestCalculator';
import SimpleInterest from './components/Calculator/SimpleInterest';
import AppContext from './components/ContextDemo/AppContext';
import LoginControl from './components/LoginControl/LoginControl';
import LoginUncontrolled from './components/LoginUncontrolled/LoginUncontrolled';

const EnhancedSimpleInterest = withInterestCalculator(SimpleInterest);
function App() {
  return (
    <div className="App">
      {/* <Welcome />
      <LoginStyling></LoginStyling>
      <Login username="admin" password="whatever" meow="test"></Login>
      <Product></Product> */}
      {/* <CounterIssue></CounterIssue> */}
      {/* <CounterClass></CounterClass> */}
      {/* <Counter></Counter> */}
      {/* <UseRefDemo></UseRefDemo> */}
      {/* <AppHoc></AppHoc> */}
      {/* <EnhancedSimpleInterest principal={10000} rate={5} time={10} /> */}
      {/* <AppContext/> */}
      {/* <LoginControl/> */}
      <LoginUncontrolled></LoginUncontrolled>
    </div>
  );
}

export default App;