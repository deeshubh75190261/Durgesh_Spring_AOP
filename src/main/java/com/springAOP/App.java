package com.springAOP;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {

		AbstractApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

		Student student = context.getBean("student", Student.class);
		// new Human().wakeUp();
		// JoinPoints (Before)
		student.studySomething();
		// JoinPoints (After)

		Employee employee = context.getBean("employee", Employee.class);
		// JoinPoints (Before)
		employee.studyAnyThing();
		// JoinPoints (After)

	}
}
