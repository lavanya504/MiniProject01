package com.nit.controller;

import java.util.Locale;
//import java.awt.print.Pageable;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nit.model.Employee;
import com.nit.repo.IEmpMgmtService;


@Controller
public class EmployeeOperationsController {
	@Autowired
	 private IEmpMgmtService empService;
	@Autowired
	private MessageSource messageSource;
	@GetMapping("/")
	 public String showHome() {
		return "home";
		
	}
	@GetMapping("/emp_report")
	 public String showEmployeeReport(Map<String, Object>map)
	 {
		Iterable<Employee> itEmps=empService.getAllEmployees();
		map.put("empList", itEmps);
		return "show_employee_report";
	 }
	@PostMapping("/emp_add")
	public String saveEmployee(@ModelAttribute("emp") Employee emp,
	                           RedirectAttributes attrs,
	                           Locale locale) {
	    // Save employee
	    empService.registerEmployee(emp);

	    // Get localized message
	    String msg = messageSource.getMessage("employee.register.success", null, locale);

	    // Add flash message
	    attrs.addFlashAttribute("resultMsg", msg);

	    return "redirect:/report"; // PRG pattern to prevent duplicate
	}
 
	@GetMapping("/emp_edit")
	public String showEditEmployeeFormPage(@RequestParam("no")int no, @ModelAttribute("emp")Employee emp){
		
			//use service
			Employee emp1=empService.getEmployeeByNo(no);
			//copy data
			BeanUtils.copyProperties(emp1, emp);
			//return LVN
			return "update_employee";
	}
		
	@PostMapping("/emp_edit")
	public String editEmployee(RedirectAttributes attrs, @ModelAttribute("emp")Employee emp)
	{
	//user service
		String msg=empService.updateEmployee(emp);
		attrs.addFlashAttribute("resultMsg",msg);
		return "redirect:emp_report";
	}
	 @GetMapping("/emp_delete")
	 public String deleteEmployee(RedirectAttributes attrs, @RequestParam int no) {
	 	String msg=empService.deleteEmployeeById(no);
	 	attrs.addFlashAttribute("resultMsg", msg);
		 return "redirect:emp_report";
	 }
	 @GetMapping("/report")	 
	 public String showEmployeeReport(
	     @PageableDefault(page = 0, size = 3, sort = "job", direction = Sort.Direction.ASC) Pageable pageable,
	     Map<String, Object> map) {

	 	Page<Employee> page = empService.getEmployeesReportDataByPage(pageable);

	 	// Fix the keys to match JSP expectations
	 	map.put("empsData", page);               // For pagination controls
	 	map.put("empList", page.getContent());   // For displaying rows

	 	return "show_employee_report";
	 }

	
	
	

}
