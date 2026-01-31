package com.springAOP;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

@Component
@EnableAspectJAutoProxy
@Aspect
public class Human {

	// @After("execution(public void study())")
	// @After("execution(public void com.springAOP.Student.study())") -- points_Cut Expression
	// @After("execution(public * study*())") //-- Method which is called advice
	@After("myPointCuts()")
	public void wakeUp() {
		System.out.println("Good Morning...!!");
	}

	// @Before("execution(public * study*())") //-- Method which is called advice
	@Before("myPointCuts()")
	public void sleep() {
		System.out.println("Good Night...!!");
	}

	@Pointcut("execution(public * study*())")
	public void myPointCuts() {

	}
}
