package com.example.auto;

import org.springframework.stereotype.Component;

@Component
public class Cloud implements ICourse {

	@Override
	public void showTopics() {
		System.out.println("Azure and Aws");
	}

}
