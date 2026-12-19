package homeworks.employee;

import homeworks.employee.exception.*;

import java.util.Scanner;

public class EmployeeDemo {

    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeStorage employeeStorage = new EmployeeStorage();
    private static final CompanyStorage companyStorage = new CompanyStorage();

    public static void main(String[] args) {
        boolean run = true;
        while (run) {
            printMenu();
            String command = scanner.nextLine().trim();

            switch (command) {
                case "0":
                    run = false;
                    System.out.println("Program finished.");
                    break;
                case "1":
                    addEmployee();
                    break;
                case "2":
                    employeeStorage.printAll();
                    break;
                case "3":
                    searchEmployeeById();
                    break;
                case "4":
                    searchEmployeesByCompanyName();
                    break;
                case "5":
                    addCompany();
                    break;
                case "6":
                    companyStorage.printAll();
                    break;
                case "7":
                    searchCompanyById();
                    break;
                case "8":
                    printEmployeesByCompanyId();
                    break;
                case "9":
                    changeEmployeeCompany();
                    break;
                case "10":
                    printEmployeeCompany();
                    break;
                case "11":
                    changeEmployeeStatus();
                    break;
                case "12":
                    searchByStatus();
                    break;
                case "13":
                    searchByDepartment();
                    break;
                case "14":
                    changeEmployeeSalary();
                    break;
                case "15":
                    printStatuses();
                    break;
                case "16":
                    printDepartments();
                    break;
                default:
                    System.out.println("Invalid command. Please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("========== EMPLOYEE MANAGEMENT ==========");
        System.out.println();
        System.out.println("0  - EXIT");
        System.out.println();
        System.out.println("1  - ADD EMPLOYEE");
        System.out.println("2  - PRINT ALL EMPLOYEES");
        System.out.println("3  - SEARCH EMPLOYEE BY ID");
        System.out.println("4  - SEARCH EMPLOYEES BY COMPANY NAME");
        System.out.println();
        System.out.println("5  - ADD COMPANY");
        System.out.println("6  - PRINT ALL COMPANIES");
        System.out.println("7  - SEARCH COMPANY BY ID");
        System.out.println("8  - PRINT EMPLOYEES BY COMPANY ID");
        System.out.println("9  - CHANGE EMPLOYEE COMPANY");
        System.out.println("10 - PRINT EMPLOYEE COMPANY");
        System.out.println();
        System.out.println("11 - CHANGE EMPLOYEE STATUS");
        System.out.println("12 - SEARCH EMPLOYEES BY STATUS");
        System.out.println("13 - SEARCH EMPLOYEES BY DEPARTMENT");
        System.out.println("14 - CHANGE EMPLOYEE SALARY");
        System.out.println("15 - PRINT AVAILABLE STATUSES");
        System.out.println("16 - PRINT AVAILABLE DEPARTMENTS");
        System.out.println();
        System.out.println("=========================================");
    }

    private static void addEmployee() {
        try {
            System.out.println("Enter employee name:");
            String name = scanner.nextLine();
            System.out.println("Enter employee surname:");
            String surname = scanner.nextLine();
            System.out.println("Enter employee ID:");
            String id = scanner.nextLine().trim();
            System.out.println("Enter employee salary:");
            double salary = Double.parseDouble(scanner.nextLine().trim());
            System.out.println("Enter employee position:");
            String position = scanner.nextLine();
            System.out.println("Enter department:");
            Department department = Department.valueOf(scanner.nextLine().trim().toUpperCase());
            System.out.println("Enter company ID:");
            String companyId = scanner.nextLine().trim();

            Company company = companyStorage.getById(companyId);
            Employee employee = new Employee(name, surname, id, salary, company, position, department);
            employeeStorage.add(employee);
            System.out.println("Employee successfully added!");
        } catch (NumberFormatException e) {
            System.out.println("Error: Salary must be a number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Department does not exist.");
        } catch (CompanyNotFoundException | DuplicateEmployeeException | InvalidSalaryException  e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchEmployeeById() {
        System.out.println("Enter employee ID:");
        String id = scanner.nextLine().trim();
        try {
            Employee employee = employeeStorage.getById(id);
            System.out.println("Employee found:");
            System.out.println(employee.getName() + " " + employee.getSurname());
            System.out.println("Position: " + employee.getPosition());
            System.out.println("Company: " + employee.getCompany().getName());
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchEmployeesByCompanyName() {
        System.out.println("Enter company name:");
        String name = scanner.nextLine().trim();
        employeeStorage.printByCompanyName(name);
    }

    private static void addCompany() {
        System.out.println("Enter company ID:");
        String id = scanner.nextLine().trim();
        System.out.println("Enter company name:");
        String name = scanner.nextLine();
        System.out.println("Enter industry:");
        String industry = scanner.nextLine();
        System.out.println("Enter country:");
        String country = scanner.nextLine();

        if (companyStorage.add(new Company(id, name, industry, country))) {
            System.out.println("Company successfully added!");
        } else {
            System.out.println("Error: Company with ID " + id + " already exists.");
        }
    }

    private static void searchCompanyById() {
        System.out.println("Enter company ID:");
        String id = scanner.nextLine().trim();
        try {
            Company company = companyStorage.getById(id);
            System.out.println("Company found:\n");
            System.out.println(company);
        } catch (CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void printEmployeesByCompanyId() {
        System.out.println("Enter company ID:");
        String id = scanner.nextLine().trim();
        try {
            Company company = companyStorage.getById(id);
            System.out.println("Company: " + company.getName());
            System.out.println();
            employeeStorage.printByCompanyId(id);
        } catch (CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void changeEmployeeCompany() {
        System.out.println("Enter employee ID:");
        String id = scanner.nextLine().trim();
        try {
            Employee employee = employeeStorage.getById(id);
            System.out.println("Current company: " + employee.getCompany().getName());
            System.out.println("Enter new company ID:");
            String newCompanyId = scanner.nextLine().trim();

            Company newCompany = companyStorage.getById(newCompanyId);
            employee.setCompany(newCompany);
            System.out.println("Employee company successfully changed!");
            System.out.println("New company: " + newCompany.getName());
        } catch (EmployeeNotFoundException | CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Employee company was not changed.");
        }
    }

    private static void printEmployeeCompany() {
        System.out.println("Enter employee ID:");
        String id = scanner.nextLine().trim();
        try {
            Employee employee = employeeStorage.getById(id);
            System.out.println("Employee: " + employee.getName() + " " + employee.getSurname());
            System.out.println();
            System.out.println("Company information:");
            System.out.println(employee.getCompany());
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void changeEmployeeStatus() {
        System.out.println("Enter employee ID:");
        String id = scanner.nextLine().trim();
        try {
            Employee employee = employeeStorage.getById(id);
            System.out.println("Current status: " + employee.getStatus());
            System.out.println("Enter new status:");
            EmployeeStatus status = EmployeeStatus.valueOf(scanner.nextLine().trim().toUpperCase());
            employee.setStatus(status);
            System.out.println("Employee status successfully updated.");
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Status does not exist. Status was not changed.");
        }
    }

    private static void searchByStatus() {
        System.out.println("Enter status:");
        try {
            EmployeeStatus status = EmployeeStatus.valueOf(scanner.nextLine().trim().toUpperCase());
            employeeStorage.printByStatus(status);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Status does not exist.");
        }
    }

    private static void searchByDepartment() {
        System.out.println("Enter department:");
        try {
            Department department = Department.valueOf(scanner.nextLine().trim().toUpperCase());
            employeeStorage.printByDepartment(department);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Department does not exist.");
        }
    }

    private static void changeEmployeeSalary() {
        System.out.println("Enter employee ID:");
        String id = scanner.nextLine().trim();
        try {
            Employee employee = employeeStorage.getById(id);
            System.out.println("Current salary: " + employee.getSalary());
            System.out.println("Enter new salary:");
            double newSalary = Double.parseDouble(scanner.nextLine().trim());
            employee.setSalary(newSalary);
            System.out.println("Salary successfully updated.");
        } catch (EmployeeNotFoundException | InvalidSalaryException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error: Salary must be a number.");
        }
    }

    private static void printStatuses() {
        System.out.println("Available statuses:\n");
        for (EmployeeStatus status : EmployeeStatus.values()) {
            System.out.println(status);
        }
    }

    private static void printDepartments() {
        System.out.println("Available departments:\n");
        for (Department department : Department.values()) {
            System.out.println(department);
        }
    }
}