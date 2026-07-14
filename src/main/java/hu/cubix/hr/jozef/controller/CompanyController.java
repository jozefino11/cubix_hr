package hu.cubix.hr.jozef.controller;


import hu.cubix.hr.jozef.dto.CompanyDto;
import hu.cubix.hr.jozef.dto.CompanySummaryDto;
import hu.cubix.hr.jozef.dto.EmployeeDto;
import hu.cubix.hr.jozef.model.Employee;
import hu.cubix.hr.jozef.service.DefaultEmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {


    private Map<Long, CompanyDto> companies = new HashMap<>();

    {
        companies.put(1L, new CompanyDto(1L, 11569, "IBM", "Seattle",
                new ArrayList<>(
                        List.of(new EmployeeDto(1L, "developer", 500000, LocalDateTime.of(2020, 7, 22, 10, 40)),
                                new EmployeeDto(2L, "engineer", 600000, LocalDateTime.of(2018, 1, 15, 8, 0))
                        ))
        ));

        companies.put(2L, new CompanyDto(2L, 7743, "Samsung", "Tokio",
                new ArrayList<>(
                        List.of(new EmployeeDto(1L, "teacher", 400000, LocalDateTime.of(2012, 6, 12, 8, 0)),
                                new EmployeeDto(2L, "administrator", 350000, LocalDateTime.of(2022, 9, 20, 9, 0))
                        ))
        ));
    }


    @GetMapping()
    public List<CompanyDto> findAll() {
        return new ArrayList<>(companies.values());
    }


    @GetMapping("/{id}")
    public ResponseEntity<CompanyDto> findById(@PathVariable long id) {
        CompanyDto companyDto = companies.get(id);
        if (companyDto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(companyDto);
    }


    @PostMapping
    public ResponseEntity<CompanyDto> create(@RequestBody CompanyDto companyDto) {
        if (companies.containsKey(companyDto.getId()))
            return ResponseEntity.badRequest().build();

        companies.put(companyDto.getId(), companyDto);
        return ResponseEntity.ok(companyDto);
    }


    @PutMapping("/{id}")
    public ResponseEntity<CompanyDto> update(@PathVariable long id, @RequestBody CompanyDto companyDto) {
        companyDto.setId(id);
        if (!companies.containsKey(id))
            return ResponseEntity.notFound().build();

        companies.put(id, companyDto);
        return ResponseEntity.ok(companyDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        companies.remove(id);
    }


    @GetMapping(params = "full")
    public List<?> findAllCompany(@RequestParam(defaultValue = "false") boolean full) {

        if (full) {
            return new ArrayList<>(companies.values());
        }

        return companies.values().stream()
                .map(c -> new CompanySummaryDto(
                        c.getId(),
                        c.registration_number,
                        c.getNameOfCompany(),
                        c.getAddress()
                ))
                .toList();
    }


    @GetMapping(value = "/{id}", params = "full")
    public ResponseEntity<?> findCompanyById(@RequestParam(defaultValue = "false") boolean full, @PathVariable long id) {
        CompanyDto companyDto = companies.get(id);

        if (full) {

            if (companyDto == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(companyDto);
        }

        if (companyDto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(new CompanySummaryDto(
                companyDto.getId(), companyDto.getRegistration_number(), companyDto.getNameOfCompany(), companyDto.getAddress()
        ));

    }

    @PostMapping("/addnewemployee/{id}")
    public ResponseEntity<CompanyDto> addNewEmployeeToCompany(@RequestBody EmployeeDto employeeDto, @PathVariable Long id) {
        CompanyDto companyDto = companies.get(id);
        if (companyDto == null) {
            return ResponseEntity.notFound().build();
        }
        companyDto.getEmployeesOfCompany().add(employeeDto);
        return ResponseEntity.ok(companyDto);
    }


    @DeleteMapping("/{companyId}/{employeeId}")
    public void delete(@PathVariable long companyId, @PathVariable long employeeId) {
        List<EmployeeDto> employees = companies.get(companyId).getEmployeesOfCompany();


        employees.removeIf(employeeDto -> employeeDto.getId().equals(employeeId));
    }


    @PostMapping("/replaceemployeelist/{id}")
    public CompanyDto replaceEmployeeList(@RequestBody List<EmployeeDto> employeesOfCompany, @PathVariable Long id) {
        CompanyDto companyDto = companies.get(id);
        companyDto.setEmployeesOfCompany(employeesOfCompany);
        return companyDto;
    }


}
