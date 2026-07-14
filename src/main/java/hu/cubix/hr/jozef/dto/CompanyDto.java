package hu.cubix.hr.jozef.dto;

import java.util.List;

public class CompanyDto {
    public Long id;
    public int registration_number;
    public String nameOfCompany;
    public String address;
    public List<EmployeeDto> employeesOfCompany;

    public CompanyDto(Long id, int registration_number, String nameOfCompany, String address, List<EmployeeDto> employeesOfCompany) {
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

    public List<EmployeeDto> getEmployeesOfCompany() {
        return employeesOfCompany;
    }

    public void setEmployeesOfCompany(List<EmployeeDto> employeesOfCompany) {
        this.employeesOfCompany = employeesOfCompany;
    }
}
