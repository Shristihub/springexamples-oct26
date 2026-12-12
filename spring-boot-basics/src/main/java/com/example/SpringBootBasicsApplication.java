package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.setter.Employee;
import com.spring.constr.Student;

@SpringBootApplication(scanBasePackages = {"com.example","com.spring"})
public class SpringBootBasicsApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootBasicsApplication.class, args);
	}

	// create an ref of the IoContainer

	// @Autowired
	// ApplicationContext context;

	// get the employee object from the IoCContainer
	// and inject the Employee class

	@Autowired
	private Employee employee;

	private Student student;

	@Autowired
	public void setStudent(Student student) {
		this.student = student;
	}

	@Override
	public void run(String... args) throws Exception {
//		Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);
		System.out.println();
		// bean name is the class name in lower case
//		Employee employee = (Employee) context.getBean("employee");

		// just print the employee
		System.out.println(employee);

		System.out.println(student);

	}

}
