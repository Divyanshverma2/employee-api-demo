package com.employee.service;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

	public String employeeDemo() {
		return "employee Demo";
	}

	public String query(int id, String sname) {

		String output = id + "," + sname;
		System.out.println(output);
		return output;
	}

}
