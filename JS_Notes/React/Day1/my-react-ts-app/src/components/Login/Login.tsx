/*
Take this React component written in JS and convert it to an 
equivalent functional component in a .tsx file.  Add comments 
to help explain the difference between the use of JavaScript 
and TypeScript in this context.
*/


import Button from 'react-bootstrap/Button';


// TypeScript: Define an interface to specify the expected props
// JavaScript does not require or support this type declaration.
interface LoginProps {
    username: string;
    password: string;
}

// TypeScript: LoginProps tells React what properties the component expects
// and what data types those properties should have.
// JavaScript would simply use ({ username, password, meow }).
export default function Login ({ username, password }: LoginProps) {
    return (
        <div>
            <h1>Login Component</h1>

            Username <input type="text" value={username} readOnly />
            <br />

            Password <input type="text" value={password} readOnly />
            <br />

            <Button variant="primary">Login</Button>
            <br />

            <Button variant="success">Sign In</Button>
            <br />

            <Button variant="warning">Register</Button>
            <br />

            <div className="red-text large-text">
                Thanks to Connect
            </div>
        </div>
    );
};

