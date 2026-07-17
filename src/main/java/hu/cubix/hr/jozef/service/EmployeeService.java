package hu.cubix.hr.jozef.service;
import hu.cubix.hr.jozef.model.Employee;

import java.util.List;


public interface EmployeeService {

    int getPayRaisePercent(Employee employee);

    List<Employee> getAllEmployees();
    Employee findById(long id);
    Employee postEmployee(Employee employee);
    Employee update(Employee employee, long id);
    void delete(long id);
    List <Employee> getEmployeesBySalaryOverLimit(Integer salaryOverLimit);
}
