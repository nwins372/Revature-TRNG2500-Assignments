interface EmployeeProps {
    id: number,
    name: string,
    department: string,
    salary: number
}

export default function Employee(props: EmployeeProps) {
    return (
        <div>
            <h2>Employee Details</h2>
            <p>{props.id}</p>
            <p>{props.name}</p>
            <p>{props.department}</p>
            <p>{props.salary}</p>
        </div>
    );
}