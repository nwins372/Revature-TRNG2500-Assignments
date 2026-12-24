import {useRef} from "react";

export default function LoginUncontrolled() {

    // create 2 references to refer to DOM elements, which does not have any
    // reference yet
    const usernameRef = useRef(null);
    const passwordRef = useRef(null);
    const handleSubmit = (e) => {
        e.preventDefault();
        // refer the DOM element {usernameRef} which is pointing to 
        // the username input DOM element
        const username = usernameRef.current.value;
        const password = passwordRef.current.value;
        alert(`Username=${username}\nPassword=${password}`);


    }
    return (
  <div>
            <h2>Login Uncontrolled Form</h2>
            <form onSubmit={handleSubmit}>
                <div>
                    <label>Username</label>
                    <input type="text" placeholder="Enter username"
                        ref={usernameRef}                    
                        />
                        {/* Populate input data with state variable */}

                </div>
                <br/>
                <div>
                    <label>Password</label>
                    <input type="text" placeholder="Enter password"
                        ref={passwordRef}
                        />      
                </div>
                <br></br>
                <button type="submit">Submit</button>
            </form>
        </div>
    );
}