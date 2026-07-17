package hu.cubix.hr.jozef.controller;

import hu.cubix.hr.jozef.mapper.EmployeeMapper;
import hu.cubix.hr.jozef.model.Employee;
import hu.cubix.hr.jozef.service.DefaultEmployeeService;
import hu.cubix.hr.jozef.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import hu.cubix.hr.jozef.dto.EmployeeDto;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private EmployeeMapper employeeMapper;



    @GetMapping
    public List<EmployeeDto> findAll() {
        List<Employee> allEmployees=employeeService.getAllEmployees();

        return employeeMapper.employeesToEmployeeDtos(allEmployees);
    }


    @GetMapping("/{id}")
    public EmployeeDto findById(@PathVariable long id) {
        Employee employee=employeeService.findById(id);
        
        return employeeMapper.employeeToDto(employee);
    }


    @PostMapping
    public EmployeeDto create(@RequestBody @Valid EmployeeDto employeeDto) {
        


        Employee employee=employeeMapper.DtoToEmployee(employeeDto);

        Employee savedEmployee=employeeService.postEmployee(employee);
        if(savedEmployee==null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

       return employeeMapper.employeeToDto(savedEmployee);
        
    }


    @PutMapping("/{id}")
    public EmployeeDto update(@PathVariable long id, @RequestBody @Valid EmployeeDto employeeDto) {
        employeeDto.setId(id);
        
            Employee employee=employeeMapper.DtoToEmployee(employeeDto);
            Employee updatedEmployee=employeeService.update(employee, id);
            
            return employeeMapper.employeeToDto(updatedEmployee);
        
    
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        employeeService.delete(id);
    }


    @GetMapping(params="salaryOverLimit")
    public List<EmployeeDto> getEmployeesOverSalary(@RequestParam Integer salaryOverLimit) {
       List <Employee> filteredEmployees=employeeService.getEmployeesBySalaryOverLimit(salaryOverLimit);

       return employeeMapper.employeesToEmployeeDtos(filteredEmployees);
    }


    @PostMapping("/getpayraisepercent")
    public int getPayRaisePercent(@RequestBody @Valid EmployeeDto employeeDto){

        Employee employee=new Employee();

        employee.setId(employeeDto.getId());
        employee.setJob(employeeDto.getJob());
        employee.setSalary(employeeDto.getSalary());
        employee.setStartOfWork(employeeDto.getStartOfWork());

         return employeeService.getPayRaisePercent(employee);
    }
}