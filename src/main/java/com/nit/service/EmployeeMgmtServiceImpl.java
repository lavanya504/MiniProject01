package com.nit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

//import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties.Pageable;
//import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.nit.model.Employee;
import com.nit.repo.IEmpMgmtService;
import com.nit.repo.IEmployeeRepository;
@Service
public class EmployeeMgmtServiceImpl implements IEmpMgmtService{
  @Autowired
    private IEmployeeRepository empRepo;
  
	@Override
	public Iterable<Employee> getAllEmployees() {
		// TODO Auto-generated method stub
		return empRepo.findAll();
	}

	@Override
	public String registerEmployee(Employee emp) {
		return "employee is saved with id value:" +empRepo.save(emp).getEmpno();
		
	}

	@Override
	public Employee getEmployeeByNo(int eno) {
		Employee emp=empRepo.findById(eno).orElseThrow(()-> new IllegalArgumentException());
		return emp;
	}

	@Override
	public String updateEmployee(Employee emp) {
		
		return "Employee is updated with having id value::"+empRepo.save(emp).getEmpno();
	}

	@Override
	public String deleteEmployeeById(int eno) {
		empRepo.deleteById(eno);
		return eno+"Employee id employee is deleted";
	}

	@Override
	public Page<Employee> getEmployeesReportDataByPage(Pageable pageable) {
		// TODO Auto-generated method stub
		return empRepo.findAll(pageable);
	}

	

	


}
