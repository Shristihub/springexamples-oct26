package com.example.auto;

import org.springframework.stereotype.Component;

@Component
public class Frontend implements ICourse {

	@Override
	public void showTopics() {
		System.out.println("Html, css, React");
	}

}
