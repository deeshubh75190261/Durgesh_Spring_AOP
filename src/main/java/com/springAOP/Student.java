package com.springAOP;

import org.springframework.stereotype.Component;

@Component
public class Student {

	public void studySomething() {
		//new Human().wakeUp();
		System.out.println("I am in school and studing right now...!!");
	}
}
