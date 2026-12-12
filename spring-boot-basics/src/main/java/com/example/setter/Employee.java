package com.example.setter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {

	private String empName;
	private int empId;
	// add Address as instance variable
	//address has to be injected in Employee class
	private Address address;
	
	
	public String getEmpName() {
		return empName;
	}
	@Value("${employee.name}")
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public int getEmpId() {
		return empId;
	}
	@Value("${employee.empId}")
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	
	
	public Address getAddress() {
		return address;
	}
	// inject address into employee using setter method
	// setter based DI
	@Autowired
	public void setAddress(Address address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Employee [empName=" + empName + ", empId=" + empId + ", address=" + address + "]";
	}
	
	
}
