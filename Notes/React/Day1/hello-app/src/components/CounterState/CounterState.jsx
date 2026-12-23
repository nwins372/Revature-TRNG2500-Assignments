import { useState } from 'react';

function Counter() {
    // useState is a react hook used to manage the state
    // inside functional components
    // creates the state variable, count, and intializes with value 0
    // setCount is a method which can change the count value
    const [count, setCount] = useState(0);

    const increment = () => {
        setCount(count + 1);
    }

    const decrement = () => {
        setCount(count - 1);
    }

    const reset = () => {
        setCount(0);
    }


    return (
        <div>
            <h2>Counter using Functional Component</h2>
            <h3>Count: {count}</h3>
            <button onClick={increment}>Increment</button>
             <button onClick={decrement}>Decrement</button>
              <button onClick={reset}>Reset</button>
        </div>
    );
}

export default Counter;