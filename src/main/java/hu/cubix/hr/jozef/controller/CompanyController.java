package hu.cubix.hr.jozef.controller;


import hu.cubix.hr.jozef.dto.CompanyDto;
import hu.cubix.hr.jozef.dto.CompanySummaryDto;
import hu.cubix.hr.jozef.dto.EmployeeDto;
import hu.cubix.hr.jozef.mapper.CompanyMapper;
import hu.cubix.hr.jozef.mapper.EmployeeMapper;
import hu.cubix.hr.jozef.model.Company;
import hu.cubix.hr.jozef.model.Employee;
import hu.cubix.hr.jozef.service.CompanyService;
import hu.cubix.hr.jozef.service.DefaultEmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    @Autowired
    CompanyService companyService;

    @Autowired
    CompanyMapper companyMapper;

    @Autowired
    EmployeeMapper employeeMapper;


    @GetMapping()
    public List<CompanyDto> findAll(){

        List<Company> allCompanies=companyService.getAllCompanies();
       return companyMapper.companiesToCompanyDtos(allCompanies);
    }


    @GetMapping("/{id}")
    public ResponseEntity<CompanyDto> findById(@PathVariable long id) {

        Company company=companyService.getCompanyById(id);
        if(company==null){
            return  ResponseEntity.notFound().build();
        }

        CompanyDto companyDto = companyMapper.companyToDto(company);

        return ResponseEntity.ok(companyDto);
    }



    @PostMapping
    public ResponseEntity<CompanyDto> create(@RequestBody CompanyDto companyDto) {


        Company company=companyMapper.DtoToCompany(companyDto);
       Company savedCompany=companyService.postCompany(company);

       if(savedCompany==null){
           return ResponseEntity.badRequest().build();
       }

        return ResponseEntity.ok(companyMapper.companyToDto(savedCompany));
    }


    @PutMapping("/{id}")
    public ResponseEntity<CompanyDto> update(@PathVariable long id, @RequestBody CompanyDto companyDto) {
        companyDto.setId(id);
        Company company=companyMapper.DtoToCompany(companyDto);

        Company updatedCompany=companyService.updateCompany(company, id);
        if(updatedCompany==null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        return ResponseEntity.ok(companyMapper.companyToDto(updatedCompany));

    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        companyService.deleteCompany(id);
    }


    @GetMapping(params="full")
    public List<?> findAllCompany(@RequestParam(defaultValue = "false") boolean full) {

        List<Company> allCompanies=companyService.getAllCompanies();
        List <CompanyDto> companyDtos=companyMapper.companiesToCompanyDtos(allCompanies);

        if (full) {

            return companyDtos;
        }

        return companyDtos.stream()
                .map(c -> new CompanySummaryDto(
                        c.getId(),
                        c.getRegistration_number(),
                        c.getNameOfCompany(),
                        c.getAddress()
                ))
                .toList();
    }


    @GetMapping(value = "/{id}", params = "full")
    public ResponseEntity<?> findCompanyById(@RequestParam (defaultValue = "false") boolean full, @PathVariable long id){

        CompanyDto searchedCompanyDto=companyMapper.companyToDto(companyService.getCompanyById(id));

        if(full){

            if(searchedCompanyDto==null){
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(searchedCompanyDto);
        }

            if(searchedCompanyDto==null){
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(new CompanySummaryDto(
                    searchedCompanyDto.getId(), searchedCompanyDto.getRegistration_number(), searchedCompanyDto.getNameOfCompany(), searchedCompanyDto.getAddress()
            ));

    }

    @PostMapping("/addnewemployee/{id}")
    public ResponseEntity<CompanyDto> addNewEmployeeToCompany(@RequestBody EmployeeDto employeeDto, @PathVariable Long id){

        Employee employee=employeeMapper.DtoToEmployee(employeeDto);
       Company searchedCompany=companyService.addNewEmployee(employee, id);


        if(searchedCompany==null){
            return ResponseEntity.notFound().build();
        }


        return ResponseEntity.ok(companyMapper.companyToDto(searchedCompany));
    }


    @DeleteMapping("/{companyId}/{employeeId}")
    public void delete(@PathVariable long companyId, @PathVariable long employeeId) {

     companyService.deleteEmployeeFromCompany(companyId, employeeId);

    }


    @PostMapping("/replaceemployeelist/{id}")
    public CompanyDto replaceEmployeeList(@RequestBody List<EmployeeDto> employeeDtoOfCompanyDto, @PathVariable Long id){

        List<Employee> employeesOfCompany=employeeMapper.employeeDtosToEmployess(employeeDtoOfCompanyDto);
        return companyMapper.companyToDto(companyService.replaceEmployeeList(employeesOfCompany, id));


    }


}
