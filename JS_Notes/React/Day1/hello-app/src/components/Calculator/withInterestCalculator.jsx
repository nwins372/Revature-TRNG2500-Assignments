function withInterestCalculator (WrappedComponent) {
  return function WithInterestCalculator({ principal, rate, time}) {
    const interest = (principal * rate * time) / 100;

    return (
        <div>
            <h2>HOC Calculator Assignment</h2>
        
      <WrappedComponent
        principal={principal}
        rate={rate}
        time={time}
        interest={interest}
      />
      </div>
    );
  };
};

export default withInterestCalculator;