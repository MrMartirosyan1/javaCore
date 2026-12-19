package homeworks.employee;

import homeworks.employee.exception.*;

public class CompanyStorage {

    private Company[] companies = new Company[10];
    private int size = 0;

    public boolean add(Company company) {
        if (find(company.getCompanyId()) != null) {
            return false;
        }
        if (size == companies.length) {
            extend();
        }
        companies[size++] = company;
        return true;
    }

    private void extend() {
        Company[] tmp = new Company[companies.length + 10];
        for (int i = 0; i < size; i++) {
            tmp[i] = companies[i];
        }
        companies = tmp;
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("No companies added yet.");
            return;
        }
        System.out.println("Companies:\n");
        for (int i = 0; i < size; i++) {
            System.out.println(companies[i].getCompanyId() + " - "
                    + companies[i].getName() + " - "
                    + companies[i].getCountry());
        }
    }

    private Company find(String id) {
        for (int i = 0; i < size; i++) {
            if (companies[i].getCompanyId().equals(id)) {
                return companies[i];
            }
        }
        return null;
    }

    public Company getById(String id) throws CompanyNotFoundException {
        Company company = find(id);
        if (company == null) {
            throw new CompanyNotFoundException("Company with ID " + id + " not found.");
        }
        return company;
    }
}