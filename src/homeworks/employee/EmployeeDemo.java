package homeworks.employee;

import java.util.Scanner;

public class EmployeeDemo {

    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeStorage storage = new EmployeeStorage();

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
                    storage.print();
                    break;
                case "3":
                    searchById();
                    break;
                case "4":
                    searchByCompany();
                    break;
                case "5":
                    searchByMinSalary();
                    break;
                case "6":
                    deleteById();
                    break;
                default:
                    System.out.println("Invalid command. Please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Please input 0 for EXIT");
        System.out.println("Please input 1 for ADD EMPLOYEE");
        System.out.println("Please input 2 for PRINT ALL EMPLOYEES");
        System.out.println("Please input 3 for SEARCH EMPLOYEE BY ID");
        System.out.println("Please input 4 for SEARCH EMPLOYEES BY COMPANY NAME");
        System.out.println("Please input 5 for SEARCH EMPLOYEES BY MINIMUM SALARY");
        System.out.println("Please input 6 for DELETE EMPLOYEE BY ID");
    }

    private static void addEmployee() {
        System.out.println("Please input employee name:");
        String name = scanner.nextLine();
        System.out.println("Please input employee surname:");
        String surname = scanner.nextLine();
        System.out.println("Please input employee ID:");
        String id = scanner.nextLine();

        if (storage.getByID(id) != null) {
            System.out.println("Employee with ID " + id + " already exists.");
            return;
        }

        System.out.println("Please input employee salary:");
        double salary;
        try {
            salary = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid salary. Employee was not added.");
            return;
        }
        System.out.println("Please input employee company:");
        String company = scanner.nextLine();
        System.out.println("Please input employee position:");
        String position = scanner.nextLine();

        Employee employee = new Employee(name, surname, id, salary, company, position);
        storage.add(employee);
        System.out.println("Employee successfully added!");
    }

    private static void searchById() {
        System.out.println("Please input employee ID:");
        String id = scanner.nextLine();
        Employee employee = storage.getByID(id);
        if (employee == null) {
            System.out.println("Employee with ID " + id + " not found.");
        } else {
            System.out.println("Employee found:");
            System.out.println(employee);
        }
    }

    private static void searchByCompany() {
        System.out.println("Please input company name:");
        String company = scanner.nextLine();
        storage.searchByCompany(company);
    }

    private static void searchByMinSalary() {
        System.out.println("Please input minimum salary:");
        try {
            double min = Double.parseDouble(scanner.nextLine());
            storage.searchByMinSalary(min);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        }
    }

    private static void deleteById() {
        System.out.println("Please input employee ID:");
        String id = scanner.nextLine();
        if (storage.deleteByID(id)) {
            System.out.println("Employee deleted.");
        } else {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }
}