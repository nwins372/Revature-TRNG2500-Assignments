// Redux store = Central place where application state is maintained
import {createStore} from "redux";
// 1st Step: Initialize the state
const initialState = { count : 0};

// 2nd Step: Create Reducer function
const counterReducer = (state = initialState, action) => {
    switch(action.type) {
        case 'INCREMENT':
            return { count: state.count + 1 };
        case 'DECREMENT':
            return { count: state.count - 1 };
        case 'RESET':
            return initialState;
        default:
            return state;
    }
}

// 3rd Step: create store
const store = createStore(counterReducer);

export default store;