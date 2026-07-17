package hu.cubix.hr.jozef.service;

import hu.cubix.hr.jozef.dto.CompanyDto;
import hu.cubix.hr.jozef.dto.EmployeeDto;
import hu.cubix.hr.jozef.model.Company;
import hu.cubix.hr.jozef.model.Employee;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CompanyService {
    private Map<Long, Company> companies = new HashMap<>();

    {
        companies.put(1L, new Company(1L, 11569, "IBM", "Seattle",
                new ArrayList<>(
                        List.of(new Employee(1L, "Kiss Pál", "developer", 500000, LocalDateTime.of(2020, 7, 22, 10, 40 )),
                                new Employee(2L, "Jakap Árpád", "engineer", 600000, LocalDateTime.of(2018, 1, 15, 8, 0 ))
                        ))
        ));

        companies.put(2L, new Company(2L, 7743, "Samsung", "Tokio",
                new ArrayList<>(
                        List.of(new Employee(1L, "Nagy Noémi", "teacher", 400000, LocalDateTime.of(2012, 6, 12, 8, 0 )),
                                new Employee(2L, "Elek Attila", "administrator", 350000, LocalDateTime.of(2022, 9, 20, 9, 0 ))
                        ))
        ));
    }


    public List<Company> getAllCompanies(){
        return new ArrayList<>(companies.values());
    }


    public Company getCompanyById(long id){
            return companies.get(id);
    }


    public Company postCompany(Company company){
        if(companies.containsKey(company.getId())){
            return null;
        }
        companies.put(company.getId(), company);
        return companies.get(company.getId());
    }

    public Company updateCompany(Company company, long id){
        if(companies.get(id)==null){
            return null;
        }

        companies.put(id, company);
        return  company;
    }

    public void deleteCompany(long id){
        companies.remove(id);
    }


    public Company addNewEmployee(Employee employee, long id){
        Company searchedCompany=companies.get(id);

        if(searchedCompany==null){
            return null;
        }

        searchedCompany.getEmployeesOfCompany().add(employee);


        return searchedCompany;
    }


    public void deleteEmployeeFromCompany(long companyId, long employeeId){

        System.out.println(companies.get(companyId).getEmployeesOfCompany());

        companies.get(companyId).getEmployeesOfCompany().removeIf(e->e.getId()==employeeId);


    }

    public Company replaceEmployeeList(List <Employee> employeesOfCompany, long id){

        companies.get(id).setEmployeesOfCompany(employeesOfCompany);
        return companies.get(id);
    }


}
