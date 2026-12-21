type Status2 = "PENDING" | "APPROVED" | "REJECTED" | "CANCELLED";

type ApprovedStatus = Extract<Status2, "APPROVED">;

let status3 : ApprovedStatus = "APPROVED";
console.log(status3);

// Error: Only approved allow for approvedstatus
// status1 = "REJECTED";