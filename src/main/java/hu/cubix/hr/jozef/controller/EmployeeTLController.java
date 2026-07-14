package hu.cubix.hr.jozef.controller;

import hu.cubix.hr.jozef.dto.EmployeeDto;
import hu.cubix.hr.jozef.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@Controller
public class EmployeeTLController {

    /*private Map<Long, Employee> employees=new HashMap<>();
    {
        employees.put(1L ,new Employee(1L, "developer", 200000, LocalDateTime.now()));
        //airports.add(new AirportDto(2, "Párizs Repülőtér", "PAR"));
    }*/

    private List<Employee> employees = new ArrayList<>();

    {
        employees.add(new Employee(1L, "Kiss Ferenc", "developer", 200000, LocalDateTime.of(2023, 6, 30, 14, 45)));
        employees.add(new Employee(2L, "Nagy Zoltán", "doctor", 300000, LocalDateTime.of(2015, 3, 11, 10, 0)));
        //airports.add(new AirportDto(2, "Párizs Repülőtér", "PAR"));
    }

    @GetMapping("/")
    public String home(Map<String, Object> model) {
        model.put("employees", employees);
        model.put("newEmployee", new Employee());
        return "index";
    }

    @PostMapping("/employee")
    public String createEmployee(Employee employee, Map<String, Object> model) {
        employees.add(employee);

        return "redirect:/";
    }

    @GetMapping("/employeeform/{id}")
    public String home(@PathVariable Long id, Model model) {
        Employee employee = employees.stream().filter(e -> e.getId().equals(id)).findFirst()
                .orElse(null);

        model.addAttribute("employee", employee);
        //model.put("newEmployee", new Employee());
        return "employeeForm";
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id) {
        Employee employee = employees.stream().filter(e -> e.getId().equals(id)).findFirst()
                .orElse(null);
        employees.remove(employee);
    }

    @PostMapping("/update-employee")
    public String updateEmployee(Employee employee) {

        Employee searchedEmployee = employees.stream().filter(e -> e.getId().equals(employee.id)).findFirst().orElseThrow(() -> new RuntimeException("Nincs ilyen elem"));

        employees.remove(searchedEmployee);
        employees.add(employee);
        return ("redirect:/");
    }

}
