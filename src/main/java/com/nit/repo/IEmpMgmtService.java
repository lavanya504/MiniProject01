package com.nit.repo;

//import org.hibernate.query.Page;
//import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nit.model.Employee;

public interface IEmpMgmtService {
	public Iterable<Employee> getAllEmployees();
	public String registerEmployee(Employee emp);
	public Employee getEmployeeByNo(int eno);
	public String updateEmployee(Employee emp);
	public String deleteEmployeeById(int eno);
	public Page<Employee> getEmployeesReportDataByPage(Pageable pageable);

}
