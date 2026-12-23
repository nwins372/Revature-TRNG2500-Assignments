import {useRef, useEffect} from "react";
export default function UseRefDemo() {

    const iElement = useRef(null);
    useEffect(() => {
        iElement.current.focus();
    });

    return (
        <div>
            <p>Username:</p>
            <input type="text" ref={iElement}></input>
            <button 
                onClick={()=> iElement.current.focus()}>
                    Focus Input 
            </button>
        </div>
    );
}