package code.logic.ems.mapper;

import code.logic.ems.dto.EmployeeDto;
import code.logic.ems.entity.Employee;

public class EmployeeMapper {
	
	public static EmployeeDto mapToEmployeeDto(Employee employee)
	{
		return new EmployeeDto(
				employee.getId(),
				employee.getFirstName(),
				employee.getLastName(),
				employee.getEmail()
				);
	}
	
//	public static Employee mapToEmployee(EmployeeDto employeeDto)
//	{
//		return new Employee(
//				employeeDto.getId(),
//				employeeDto.getFirstName(),
//				employeeDto.getLastName(),
//				employeeDto.getEmail()
//				);
//	}
	
	public static Employee mapToEmployee(EmployeeDto employeeDto) {
        Employee emp = new Employee();
        emp.setFirstName(employeeDto.getFirstName());
        emp.setLastName(employeeDto.getLastName());
        emp.setEmail(employeeDto.getEmail());
       
        return emp;
	}

}
