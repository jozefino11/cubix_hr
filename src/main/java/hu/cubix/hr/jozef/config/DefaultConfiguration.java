package hu.cubix.hr.jozef.config;

import hu.cubix.hr.jozef.service.EmployeeService;
import hu.cubix.hr.jozef.service.DefaultEmployeeService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("!smart")
public class DefaultConfiguration {

    @Bean
    public EmployeeService employeeService() {
        return new DefaultEmployeeService();
    }
}
