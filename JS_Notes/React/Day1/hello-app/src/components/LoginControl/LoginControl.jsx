import {useState} from "react";

export default function LoginControl() {

    const handleSubmit = (e) => {
        e.preventDefault();
        setUsername('');
        setPassword('');
        alert(`Form Submitted!\nUsername=${username}\nPassword=${password}`);
    }

    const handleUsernameChange = (e) => {
        setUsername(e.target.value);
    }

    const handlePasswordChange = (e) => {
        setPassword(e.target.value);
    }


    // declare state variables
    const [username, setUsername] = useState('');
    const [password, setPassword] = useState('');

    return (
        <div>
                <h2>Login Controlled Form</h2>
                <form onSubmit={handleSubmit}>
                    <div>
                        <label>Username</label>
                        <input type="text" placeholder="Enter username"
                            value={username}
                            onChange={handleUsernameChange}
                            />
                            {/* Populate input data with state variable */}

                    </div>
                    <br/>
                    <div>
                        <label>Password</label>
                        <input type="text" placeholder="Enter password"
                            value={password}
                            onChange={handlePasswordChange}
                            />      
                    </div>
                    <br></br>
                    <button type="submit">Submit</button>
                </form>
        </div>
    );
}