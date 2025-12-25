package openclose;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Cambiamos List<Object> por List<Employee>
        List<Employee> employees = new ArrayList<>();

        employees.add(new EmployeeFullTime("Pepito Pérez", 160));
        employees.add(new EmployeePartTime("Manuel Lopera", 180));

        calculateSalaryMonthly(employees);
    }

    static void calculateSalaryMonthly(List<Employee> employees) {
        for (Employee employee : employees) {
            // El Main ya no sabe cómo calcula cada uno, solo pide el resultado
            System.out.printf(
                "Empleado: %s, Pago: %.1f%n",
                employee.getFullname(),
                employee.calculateSalary()
            );
        }
    }
}