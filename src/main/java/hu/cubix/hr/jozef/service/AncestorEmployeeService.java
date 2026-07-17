package hu.cubix.hr.jozef.service;

import hu.cubix.hr.jozef.dto.EmployeeDto;
import hu.cubix.hr.jozef.model.Employee;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

abstract class AncestorEmployeeService implements EmployeeService {
    private Map<Long, Employee> employees = new HashMap<>();

    {
        employees.put(1L, new Employee(1L, "Feri", "developer", 400000, LocalDateTime.now()));
        employees.put(2L, new Employee(2L, "Laci", "teacher", 550000, LocalDateTime.now()));
    }

    @Override
   public List<Employee> getAllEmployees(){
        return new ArrayList<>(employees.values());
    }


    @Override Employee findById(long id){
        return employees.getId(id))
        
    }


    @Override
    public Employee postEmployee(Employee employee){
        if (employees.containsKey(employee.getId()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);

           return employees.put(employee)
    }


    @Override
    public Employee update(Employee employee, long id){

        if (!employees.containsKey(id))
            return ResponseStatusException(HttpStatus.Not_Found);

    employees.put(id, employee);
    return employee;

    }


    @Override
    public void delete(long id){
        employees.revome(employees.getId(id));
    }
}

