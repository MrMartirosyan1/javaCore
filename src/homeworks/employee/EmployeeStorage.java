package homeworks.employee;

public class EmployeeStorage {

        private Employee[] employees = new Employee[10];
        private int size = 0;

        public void add(Employee employee) {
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

        public void print() {
            if (size == 0) {
                System.out.println("No employees added yet.");
                return;
            }
            for (int i = 0; i < size; i++) {
                System.out.println("Employee " + (i + 1) + ":");
                System.out.println(employees[i]);
                System.out.println();
            }
        }

        public Employee getByID(String employeeID) {
            for (int i = 0; i < size; i++) {
                if (employees[i].getEmployeeID().equals(employeeID)) {
                    return employees[i];
                }
            }
            return null;
        }

        public void searchByCompany(String company) {
            boolean found = false;
            for (int i = 0; i < size; i++) {
                if (employees[i].getCompany().equalsIgnoreCase(company)) {
                    if (!found) {
                        System.out.println("Employees:\n");
                        found = true;
                    }
                    System.out.println(employees[i].getName() + " " + employees[i].getSurname()
                            + " - " + employees[i].getPosition());
                }
            }
            if (!found) {
                System.out.println("No employees found for company " + company + ".");
            }
        }


        public void searchByMinSalary(double minSalary) {
            boolean found = false;
            for (int i = 0; i < size; i++) {
                if (employees[i].getSalary() >= minSalary) {
                    System.out.println(employees[i]);
                    System.out.println();
                    found = true;
                }
            }
            if (!found) {
                System.out.println("No employees found with salary >= " + minSalary + ".");
            }
        }

        public boolean deleteByID(String employeeID) {
            for (int i = 0; i < size; i++) {
                if (employees[i].getEmployeeID().equals(employeeID)) {
                    for (int j = i; j < size - 1; j++) {
                        employees[j] = employees[j + 1];
                    }
                    employees[--size] = null;
                    return true;
                }
            }
            return false;
        }
    }

