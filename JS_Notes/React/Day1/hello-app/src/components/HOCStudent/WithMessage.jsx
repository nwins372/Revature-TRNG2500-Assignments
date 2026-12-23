
    // This HOC function WithMessage is returning a component
    // Passing a Component as an argument
export default function WithMessage(WrappedComponent) {
    return function EnhancedComponent() {
            return (
        <div>
            <h1>Welcome to React, Johnny</h1>
            <WrappedComponent/>
        </div>
    );
    }

}