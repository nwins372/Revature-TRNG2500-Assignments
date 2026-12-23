// Functional component that displays the interest passed by the HOC
const SimpleInterest = ({ principal, rate, time, interest }) => {
  return (
    <div>
      <p>Principal: ${principal.toLocaleString()}</p>
      <p>Rate: {rate}%</p>
      <p>Time: {time} Years</p>
      <p>
        <strong>Simple Interest: ${interest}</strong>
      </p>
    </div>
  );
};

export default SimpleInterest;