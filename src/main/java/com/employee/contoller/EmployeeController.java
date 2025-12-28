package com.employee.contoller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.employee.model.Employee;
import com.employee.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@GetMapping("/employee")
	public String employeeDemo() {
		
		String result = employeeService.employeeDemo();
		return result;
	}

	@GetMapping("/q/employee")
	public String queryEmployee(@RequestParam("id") int id, @RequestParam("name") String sname) {
		
		System.out.println(id);
		System.out.println(sname);
		
		String result = employeeService.query(id, sname);
		
		return result;
	}

	@PostMapping("/home")
	public Employee homeEmployee(@RequestBody Employee emp) {
		System.out.println(emp);
		return emp;
	}
@DeleteMapping("/d/employee/{id}")
public String deletEmployee(@PathVariable int id) {
System.out.println(id+"==");

return "demployee";
}
}
