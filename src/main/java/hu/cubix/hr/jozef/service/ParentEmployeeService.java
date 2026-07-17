package hu.cubix.hr.jozef.service;

import hu.cubix.hr.jozef.model.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

abstract class
ParentEmployeeService implements EmployeeService {
    private Map<Long, Employee> employees = new HashMap<>();

    {
        employees.put(1L, new Employee(1L, "Feri", "developer", 400000, LocalDateTime.now()));
        employees.put(2L, new Employee(2L, "Laci", "teacher", 550000, LocalDateTime.now()));
    }

    @Override
   public List<Employee> getAllEmployees(){
        return new ArrayList<>(employees.values());
    }

    @Override
    public Employee findById(long id){
        return employees.get(id);
        
    }


    @Override
    public Employee postEmployee(Employee employee){
        if (employees.containsKey(employee.getId()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);

           employees.put(employee.getId(), employee);
           return employee;
    }


    @Override
    public Employee update(Employee employee, long id){

        if (!employees.containsKey(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);

    employees.put(id, employee);
    return employee;

    }


    @Override
    public void delete(long id){
        employees.remove(id);
    }


    @Override
    public List <Employee> getEmployeesBySalaryOverLimit(Integer salaryOverLimit){
        List <Employee> result=new ArrayList<>();
        for (Employee employee: employees.values()) {
            if (employee.getSalary() > salaryOverLimit) {

                result.add(employee);
            }
        }
        return result;
    }
}

