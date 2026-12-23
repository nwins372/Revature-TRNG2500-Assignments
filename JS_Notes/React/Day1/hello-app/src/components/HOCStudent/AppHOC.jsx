import WithMessage from "./WithMessage";
import Student from "./Student";
const EnhancedStudent = WithMessage(Student);
export default function AppHOC() {
    return (
        <div>
            <h2>Higher Order Component Demo</h2>
            <EnhancedStudent/>
        </div>
    );
}