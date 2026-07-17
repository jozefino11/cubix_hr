package hu.cubix.hr.jozef.mapper;

import hu.cubix.hr.jozef.dto.EmployeeDto;
import hu.cubix.hr.jozef.model.Employee;
import org.mapstruct.Mapper;

import java.util.List;


@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    public EmployeeDto employeeToDto(Employee employee);
    public List<EmployeeDto> employeesToEmployeeDtos(List<Employee> employees);
    public Employee DtoToEmployee(EmployeeDto employeeDto);
    public List<Employee> employeeDtosToEmployess(List<EmployeeDto> employeeDtos);
}
