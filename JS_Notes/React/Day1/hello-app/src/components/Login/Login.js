import Button from 'react-bootstrap/Button';
import "./Login.css";

const Login = ({username, password, meow}) => {
    return (
        <div>
      <h1> Login Component</h1>
      Username <input type = "text" value ={username}/>
        <br></br>
        Password <input type = "text" value ={password}/>
        <br></br>
        <Button variant="primary">Login</Button> <br></br>
        <Button variant="success">Sign In</Button><br></br>
        <Button variant="warning">Register</Button><br></br>
        <div className="red-text large-text">Thanks to Connect</div>
    </div>
    );
}

export default Login;