import React from 'react';
import logo from './logo.svg';
import Employee from "./components/Employee/Employee"
import EmployeeState from "./components/Employee/EmployeeState"
import Login from "./components/Login/Login";

import './App.css';

function App() {
  return (
    <div className="App">
      {/* <EmployeeState 
      id={100}
      name="Eric"
      department="IT"
      salary={50000}/>
      <EmployeeState 
      id={101}
      name="Frank"
      department="HR"
      salary={70000}/>
            <EmployeeState 
      id={102}
      name="Daniel"
      department="IT"
      salary={75000}/> */}
    <Login
    username="Bob"
    password="12345"
/>
    </div>
  );
}

export default App;
