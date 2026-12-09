package homeworks.employee;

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
                default:
                    System.out.println("Invalid command. Please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("========== EMPLOYEE MANAGEMENT ==========");
        System.out.println();
        System.out.println("0 - EXIT");
        System.out.println();
        System.out.println("1 - ADD EMPLOYEE");
        System.out.println("2 - PRINT ALL EMPLOYEES");
        System.out.println("3 - SEARCH EMPLOYEE BY ID");
        System.out.println("4 - SEARCH EMPLOYEES BY COMPANY NAME");
        System.out.println();
        System.out.println("5 - ADD COMPANY");
        System.out.println("6 - PRINT ALL COMPANIES");
        System.out.println("7 - SEARCH COMPANY BY ID");
        System.out.println("8 - PRINT EMPLOYEES BY COMPANY ID");
        System.out.println("9 - CHANGE EMPLOYEE COMPANY");
        System.out.println("10 - PRINT EMPLOYEE COMPANY");
        System.out.println();
        System.out.println("=========================================");
    }

    private static void addEmployee() {
        System.out.println("Enter employee name:");
        String name = scanner.nextLine();
        System.out.println("Enter employee surname:");
        String surname = scanner.nextLine();
        System.out.println("Enter employee ID:");
        String id = scanner.nextLine();

        if (employeeStorage.getById(id) != null) {
            System.out.println("Employee with ID " + id + " already exists.");
            return;
        }

        System.out.println("Enter employee salary:");
        double salary;
        try {
            salary = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid salary. Employee was not added.");
            return;
        }

        System.out.println("Enter employee position:");
        String position = scanner.nextLine();
        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine();

        Company company = companyStorage.getById(companyId);
        if (company == null) {
            System.out.println("Company with ID " + companyId + " not found.");
            System.out.println("Please add the company first.");
            return;
        }

        Employee employee = new Employee(name, surname, id, salary, company, position);
        employeeStorage.add(employee);
        System.out.println("Employee successfully added!");
    }

    private static void searchEmployeeById() {
        System.out.println("Enter employee ID:");
        String id = scanner.nextLine();
        Employee employee = employeeStorage.getById(id);
        if (employee == null) {
            System.out.println("Employee with ID " + id + " not found.");
        } else {
            System.out.println("Employee found:");
            System.out.println(employee.getName() + " " + employee.getSurname());
            System.out.println("Position: " + employee.getPosition());
            System.out.println("Company: " + employee.getCompany().getName());
        }
    }

    private static void searchEmployeesByCompanyName() {
        System.out.println("Enter company name:");
        String name = scanner.nextLine();
        employeeStorage.printByCompanyName(name);
    }

    private static void addCompany() {
        System.out.println("Enter company ID:");
        String id = scanner.nextLine();

        if (companyStorage.getById(id) != null) {
            System.out.println("Company with ID " + id + " already exists.");
            return;
        }

        System.out.println("Enter company name:");
        String name = scanner.nextLine();
        System.out.println("Enter industry:");
        String industry = scanner.nextLine();
        System.out.println("Enter country:");
        String country = scanner.nextLine();

        companyStorage.add(new Company(id, name, industry, country));
        System.out.println("Company successfully added!");
    }

    private static void searchCompanyById() {
        System.out.println("Enter company ID:");
        String id = scanner.nextLine();
        Company company = companyStorage.getById(id);
        if (company == null) {
            System.out.println("Company not found.");
        } else {
            System.out.println("Company found:\n");
            System.out.println(company);
        }
    }

    private static void printEmployeesByCompanyId() {
        System.out.println("Enter company ID:");
        String id = scanner.nextLine();
        Company company = companyStorage.getById(id);
        if (company == null) {
            System.out.println("Company not found.");
            return;
        }
        System.out.println("Company: " + company.getName());
        System.out.println();
        employeeStorage.printByCompanyId(id);
    }

    private static void changeEmployeeCompany() {
        System.out.println("Enter employee ID:");
        String id = scanner.nextLine();
        Employee employee = employeeStorage.getById(id);
        if (employee == null) {
            System.out.println("Employee with ID " + id + " not found.");
            return;
        }

        System.out.println("Current company: " + employee.getCompany().getName());
        System.out.println("Enter new company ID:");
        String newCompanyId = scanner.nextLine();

        Company newCompany = companyStorage.getById(newCompanyId);
        if (newCompany == null) {
            System.out.println("Company with ID " + newCompanyId + " not found.");
            System.out.println("Employee company was not changed.");
            return;
        }

        employee.setCompany(newCompany);
        System.out.println("Employee company successfully changed!");
        System.out.println("New company: " + newCompany.getName());
    }

    private static void printEmployeeCompany() {
        System.out.println("Enter employee ID:");
        String id = scanner.nextLine();
        Employee employee = employeeStorage.getById(id);
        if (employee == null) {
            System.out.println("Employee with ID " + id + " not found.");
            return;
        }
        System.out.println("Employee: " + employee.getName() + " " + employee.getSurname());
        System.out.println();
        System.out.println("Company information:");
        System.out.println(employee.getCompany());
    }
}