package hu.cubix.hr.jozef.controller;

import hu.cubix.hr.jozef.model.Employee;
import hu.cubix.hr.jozef.service.DefaultEmployeeService;
import hu.cubix.hr.jozef.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import hu.cubix.hr.jozef.dto.EmployeeDto;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    private Map<Long, EmployeeDto> employees = new HashMap<>();

    {
        employees.put(1L, new EmployeeDto(1L, "developer", 400000, LocalDateTime.now()));
        employees.put(2L, new EmployeeDto(2L, "teacher", 550000, LocalDateTime.now()));
    }

    @GetMapping
    public List<EmployeeDto> findAll() {
        return new ArrayList<>(employees.values());
    }


    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> findById(@PathVariable long id) {
        EmployeeDto employeeDto = employees.get(id);
        if (employeeDto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employeeDto);
    }


    @PostMapping
    public ResponseEntity<EmployeeDto> create(@RequestBody EmployeeDto employeeDto) {
        if (employees.containsKey(employeeDto.getId()))
            return ResponseEntity.badRequest().build();

        employees.put(employeeDto.getId(), employeeDto);
        return ResponseEntity.ok(employeeDto);
    }


    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> update(@PathVariable long id, @RequestBody EmployeeDto employeeDto) {
        employeeDto.setId(id);
        if (!employees.containsKey(id))
            return ResponseEntity.notFound().build();

        employees.put(id, employeeDto);
        return ResponseEntity.ok(employeeDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        employees.remove(id);
    }

    @GetMapping(params = "salaryOverLimit")
    public List<EmployeeDto> getEmployeesOverSalary(@RequestParam Integer salaryOverLimit) {
        List<EmployeeDto> result = new ArrayList<>();
        for (EmployeeDto employee : employees.values()) {
            if (employee.getSalary() > salaryOverLimit) {

                result.add(employee);
            }
        }
        return result;
    }


    @PostMapping("/getpayraisepercent")
    public int getPayRaisePercent(@RequestBody EmployeeDto employeeDto) {

        Employee employee = new Employee();

        employee.setId(employeeDto.getId());
        employee.setJob(employeeDto.getJob());
        employee.setSalary(employeeDto.getSalary());
        employee.setStartOfWork(employeeDto.getStartOfWork());

        return employeeService.getPayRaisePercent(employee);
    }
}