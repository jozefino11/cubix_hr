package hu.cubix.hr.jozef.model;

import hu.cubix.hr.jozef.dto.EmployeeDto;

import java.util.List;

public class Company {
    public Long id;
    public int registration_number;
    public String nameOfCompany;
    public String address;
    public List<Employee> employeesOfCompany;

    public Company(Long id, int registration_number, String nameOfCompany, String address, List<Employee> employeesOfCompany) {
        this.id = id;
        this.registration_number = registration_number;
        this.nameOfCompany = nameOfCompany;
        this.address = address;
        this.employeesOfCompany = employeesOfCompany;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getRegistration_number() {
        return registration_number;
    }

    public void setRegistration_number(int registration_number) {
        this.registration_number = registration_number;
    }

    public String getNameOfCompany() {
        return nameOfCompany;
    }

    public void setNameOfCompany(String nameOfCompany) {
        this.nameOfCompany = nameOfCompany;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Employee> getEmployeesOfCompany() {
        return employeesOfCompany;
    }

    public void setEmployeesOfCompany(List<Employee> employeesOfCompany) {
        this.employeesOfCompany = employeesOfCompany;
    }
}
