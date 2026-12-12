package com.spring.constr;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

	private String studName;
	private Department department;

	// inject department using constructor
	// generate const with ONLY department - this is class
	// no need to use @Autowired as it is implicit
	public Student(Department department) {
		super();
		this.department = department;
	}

	public String getStudName() {
		return studName;
	}

	@Value("${student.name}")
	public void setStudName(String studName) {
		this.studName = studName;
	}

	@Override
	public String toString() {
		return "Student [studName=" + studName + ", department=" + department + "]";
	}

}
