package code.logic.ems.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import code.logic.ems.dto.EmployeeDto;
import code.logic.ems.entity.Employee;
import code.logic.ems.exception.ResourceNotFoundException;
import code.logic.ems.mapper.EmployeeMapper;
import code.logic.ems.repository.EmployeeRepository;

@Service
public class EmployeeServiceImple implements EmployeeService {
	
	
	
	private final EmployeeRepository employeeRepository;

    public EmployeeServiceImple(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
	
	@Override
	public EmployeeDto createEmployee(EmployeeDto employeeDto)
	{
		Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
		Employee createEmployee = employeeRepository.save(employee);
		return EmployeeMapper.mapToEmployeeDto(createEmployee);
	}

	@Override
	public EmployeeDto getEmployeeById(Long employeeId) {
		Employee employee = employeeRepository.findById(employeeId).orElseThrow(
				()->new ResourceNotFoundException("Employee is not Exists with given Id:"+employeeId));
		return EmployeeMapper.mapToEmployeeDto(employee);
	}

	@Override
	public List<EmployeeDto> getAllEmployees() {
		List<Employee> employees = employeeRepository.findAll();
		return employees.stream().map((employee)->EmployeeMapper.mapToEmployeeDto(employee)).collect(Collectors.toList());
	}

	@Override
	public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updateEmployee) {
		Employee employee = employeeRepository.findById(employeeId).orElseThrow(
				()-> new ResourceNotFoundException("Employee in not exists with given id:"+employeeId));
		employee.setFirstName(updateEmployee.getFirstName());
		employee.setLastName(updateEmployee.getLastName());
		employee.setEmail(updateEmployee.getEmail());
		
		Employee updaEmployee = employeeRepository.save(employee);
		return EmployeeMapper.mapToEmployeeDto(updaEmployee);
	
	}

	@Override
	public void deleteEmployee(Long employeeId) {
		Employee employee = employeeRepository.findById(employeeId).orElseThrow(
				()-> new ResourceNotFoundException("Employee in not exists with given id:"+employeeId));
		employeeRepository.deleteById(employeeId);
		
	}

	
}
