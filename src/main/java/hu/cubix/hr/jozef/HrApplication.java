package hu.cubix.hr.jozef;

import hu.cubix.hr.jozef.model.Employee;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;

import hu.cubix.hr.jozef.service.EmployeeService;
import hu.cubix.hr.jozef.service.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


@SpringBootApplication
public class HrApplication implements CommandLineRunner {
    @Autowired
    SalaryService salaryService;
    private Employee employee;

    public static void main(String[] args) {
        SpringApplication.run(HrApplication.class, args);
    }


    @Override
    public void run(String... args) throws Exception {

        Employee employee1 = new Employee(1L, "Erős János", "doctor", 100000, LocalDate.of(2020, Month.JANUARY, 18).atStartOfDay());
        Employee employee2 = new Employee(2L, "Hajós Béla", "engineer", 100000, LocalDate.of(2010, Month.DECEMBER, 27).atStartOfDay());
        salaryService.getNewSalary(employee1);
        salaryService.getNewSalary(employee2);
        System.out.println(employee1.getSalary());
        System.out.println(employee2.getSalary());


        //salaryService.getNewSalary(new Employee(56L, "doctor", 100000, LocalDateTime.now()));


    }
}
