import {UserContext} from "./UserContext";
import {useContext} from "react";
export default function Child() {
    // Access data from context

    const user = useContext(UserContext);
    return (
        <div>
            <h2>Welcome, {user}</h2>
        </div>
    );
}