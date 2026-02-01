package code.logic.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import code.logic.ems.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
