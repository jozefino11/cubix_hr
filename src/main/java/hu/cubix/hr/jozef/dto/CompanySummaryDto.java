package hu.cubix.hr.jozef.dto;

public class CompanySummaryDto {
    public Long id;
    public int registration_number;
    public String nameOfCompany;
    public String address;

    public CompanySummaryDto(Long id, int registration_number, String nameOfCompany, String address) {
        this.id = id;
        this.registration_number = registration_number;
        this.nameOfCompany = nameOfCompany;
        this.address = address;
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
}
