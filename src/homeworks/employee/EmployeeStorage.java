package homeworks.employee;

public class EmployeeStorage {

    private Employee[] employees = new Employee[10];
    private int size = 0;

    public boolean add(Employee employee) {
        if (getById(employee.getEmployeeID()) != null) {
            return false;
        }
        if (size == employees.length) {
            extend();
        }
        employees[size++] = employee;
        return true;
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

    public Employee getById(String id) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(id)) {
                return employees[i];
            }
        }
        return null;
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
}