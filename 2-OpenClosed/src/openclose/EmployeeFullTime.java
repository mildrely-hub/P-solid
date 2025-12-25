package openclose;

public class EmployeeFullTime implements Employee {
    private String fullname;
    private int hoursWorked;

    public EmployeeFullTime(String fullname, int hoursWorked) {
        this.fullname = fullname;
        this.hoursWorked = hoursWorked;
    }

    public String getFullname() { return fullname; }
    public int getHoursWorked() { return hoursWorked; }

    @Override
    public double calculateSalary() {
        return 30000 * hoursWorked;
    }
}