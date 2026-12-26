import {configureStore} from "@reduxjs/toolkit";
import counterReducer from "../features/counter/counterSlice";

// Redux Store to maintain application global state
const store = configureStore({
    reducer: {
        // Register the counterReducer specified with the key "counter"
        counter: counterReducer
    }
})

export default store;