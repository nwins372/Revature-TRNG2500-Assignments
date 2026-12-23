import {useState} from "react";
interface EmployeeProps {
    id: number,
    name: string,
    department: string,
    salary: number
}

export default function EmployeeState(props: EmployeeProps) {

    // Intialize obj with props
    const [employee, setEmployee] = useState<EmployeeProps>(props);

    const updateName = () => {
        setEmployee(
            {
            ...employee,
            name: 'Garry'
        }
    )
    }

        const updateDepartment = () => {
        setEmployee(
            {
            ...employee,
            department: 'Development'
        }
    )
    }

    const updateSalary = () => {
        setEmployee(
            {
            ...employee,
            salary: 10
        }
    )
    }

    return (
        <div>
            <h2>Employee Details</h2>
            <p>{employee.id}</p>
            <p>{employee.name}</p>
            <p>{employee.department}</p>
            <p>{employee.salary}</p>

            <button onClick={updateName}>Update Name</button>
            <button onClick={updateDepartment}>Update Department</button>
            <button onClick={updateSalary}>Update Salary</button>
        </div>
    )
}