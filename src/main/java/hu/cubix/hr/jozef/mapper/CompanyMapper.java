package hu.cubix.hr.jozef.mapper;

import hu.cubix.hr.jozef.dto.CompanyDto;
import hu.cubix.hr.jozef.dto.EmployeeDto;
import hu.cubix.hr.jozef.model.Company;
import hu.cubix.hr.jozef.model.Employee;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CompanyMapper {
    public CompanyDto companyToDto(Company company);
    public List<CompanyDto> companiesToCompanyDtos(List<Company> companies);
    public Company DtoToCompany(CompanyDto companyDto);
}
