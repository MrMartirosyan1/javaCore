package homeworks.employee;

import homeworks.employee.exception.*;

public class EmployeeStorage {

    private Employee[] employees = new Employee[10];
    private int size = 0;

    public void add(Employee employee) throws DuplicateEmployeeException {
        if (find(employee.getEmployeeID()) != null) {
            throw new DuplicateEmployeeException(
                    "Employee with ID " + employee.getEmployeeID() + " already exists.");
        }
        if (size == employees.length) {
            extend();
        }
        employees[size++] = employee;
    }

    private void extend() {
        Employee[] tmp = new Employee[employees.length + 10];
        for (int i = 0; i < size; i++) {
            tmp[i] = employees[i];
        }
        employees = tmp;
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("No employees added yet.");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println(employees[i]);
            System.out.println();
        }
    }

    private Employee find(String id) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(id)) {
                return employees[i];
            }
        }
        return null;
    }

    public Employee getById(String id) throws EmployeeNotFoundException {
        Employee employee = find(id);
        if (employee == null) {
            throw new EmployeeNotFoundException("Employee with ID " + id + " not found.");
        }
        return employee;
    }

    public void printByCompanyName(String name) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            Company company = employees[i].getCompany();
            if (company != null && company.getName().equalsIgnoreCase(name)) {
                if (!found) {
                    System.out.println("Employees:\n");
                    found = true;
                }
                System.out.println(employees[i].getEmployeeID() + " - "
                        + employees[i].getName() + " " + employees[i].getSurname());
            }
        }
        if (!found) {
            System.out.println("No employees found for company " + name + ".");
        }
    }

    public void printByCompanyId(String id) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            Company company = employees[i].getCompany();
            if (company != null && company.getCompanyId().equals(id)) {
                if (!found) {
                    System.out.println("Employees:");
                    found = true;
                }
                System.out.println(employees[i].getEmployeeID() + " - "
                        + employees[i].getName() + " " + employees[i].getSurname());
            }
        }
        if (!found) {
            System.out.println("No employees found for company ID " + id + ".");
        }
    }

    public void printByStatus(EmployeeStatus status) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (employees[i].getStatus() == status) {
                if (!found) {
                    System.out.println("Employees with status " + status + ":\n");
                    found = true;
                }
                System.out.println(employees[i].getEmployeeID() + " - "
                        + employees[i].getName() + " " + employees[i].getSurname());
            }
        }
        if (!found) {
            System.out.println("No employees found with status " + status + ".");
        }
    }

    public void printByDepartment(Department department) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (employees[i].getDepartment() == department) {
                if (!found) {
                    System.out.println("Employees in " + department + ":\n");
                    found = true;
                }
                System.out.println(employees[i].getEmployeeID() + " - "
                        + employees[i].getName() + " " + employees[i].getSurname());
            }
        }
        if (!found) {
            System.out.println("No employees found in " + department + ".");
        }
    }
}