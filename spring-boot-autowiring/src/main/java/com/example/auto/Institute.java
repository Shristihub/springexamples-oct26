package com.example.auto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Institute {

	// has ICourse as property
	// autowiring by type
	@Autowired
	@Qualifier("frontend") // used to choose one single bean
	ICourse course;  // equivalent to ICourse course= new Frontend()
	
	//autowiring by name
	@Autowired   // the instance variable name is same as that of the bean name
	ICourse backend; // equivalent to ICourse course= new Backend()
	
	//autowiring  by Constructor
	// no need of @Autowired annotation
	ICourse ncloud;
	public Institute(@Qualifier("cloud")ICourse ncloud) {
		super();
		this.ncloud = ncloud;
	}


	public void getAllDetails(String choice) {
//		call the method of the interface
		if(choice.equals("fe")) {
			System.out.println("Frontend courses");
     		course.showTopics();
		} else if(choice.equals("be")) {
			System.out.println("Backend courses");
			backend.showTopics();
		} else if(choice.equals("cloud")) {
			System.out.println("Cloud courses");
			ncloud.showTopics();
		} else
			System.out.println("no course available");
		
	}
}
