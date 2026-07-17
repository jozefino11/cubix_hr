package hu.cubix.hr.jozef.service;

import hu.cubix.hr.jozef.model.Employee;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

//@Service
public class DefaultEmployeeService extends ParentEmployeeService{
    @Override
    public int getPayRaisePercent(Employee employee){
        return 5;
    }
}
