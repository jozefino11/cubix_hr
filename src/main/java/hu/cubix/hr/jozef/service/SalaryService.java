package hu.cubix.hr.jozef.service;

import hu.cubix.hr.jozef.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class SalaryService {
    @Autowired
    private EmployeeService employeeService;
    private Employee employee;

    public void getNewSalary(Employee employee) {
        float f1 = employee.getSalary() * ((100f + employeeService.getPayRaisePercent(employee)) / 100);
        int newSalary = (int) f1;
        employee.setSalary(newSalary);

    }

    ;

}
