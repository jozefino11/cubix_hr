package hu.cubix.hr.jozef.service;

import hu.cubix.hr.jozef.config.HrConfigurationProperties;
import hu.cubix.hr.jozef.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

//@Service
public class SmartEmployeeService implements EmployeeService {

    @Autowired
    HrConfigurationProperties config;

    @Override
    public int getPayRaisePercent(Employee employee) {
        LocalDateTime start = employee.startOfWork;
        LocalDateTime end = LocalDateTime.now();

        long Days = ChronoUnit.DAYS.between(start, end);
        long workedYears = Days / 365;


        if (workedYears >= config.getLimit3()) return config.getPayRaisePercent3();
        if (workedYears >= config.getLimit2()) return config.getPayRaisePercent2();
        if (workedYears >= config.getLimit1()) return config.getPayRaisePercent1();
        else return 0;


    }
}
