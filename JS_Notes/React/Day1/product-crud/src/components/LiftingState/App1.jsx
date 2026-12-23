import {useState} from "react";
import LoginLiftingState from "./LiftingState";
import Welcome from "./Welcome";

export default function App1() {
    const [username, setUsername] = useState("David");
    return (
        <div>
            <h2>My App1 Component</h2>
            <LoginLiftingState username={username} setUsername={setUsername}/>
            <Welcome username={username}/>
        </div>
    );
}

