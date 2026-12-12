package com.spring.setter;

import java.util.Arrays;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class EmpMain {

	public static void main(String[] args) {
		//create the IoC container
		// the IoC container creates the java objects- spring beans for all classes
		//annotated with @Component, @Service
		ApplicationContext context = new AnnotationConfigApplicationContext("com.spring");
		// get the spring bean
		// bean name is the class name in lower case
		Employee employee =  (Employee)context.getBean("employee");
		System.out.println(employee);
		
		Arrays.stream(context.getBeanDefinitionNames()).forEach(System.out::println);;
		
	}

}
