package org.example;

import org.example.bean.Car;
import org.example.component.ApplicationAwareTest;
import org.example.config.TestConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @Description TODO
 * @Date 2025/12/16 8:21
 * @Auth byz
 */
public class Main {
	public static void main(String[] args) {
		System.out.println("Asdasdad");
//		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
//		Car car = (Car)context.getBean("car1");
//		System.out.println(car);

		ApplicationContext applicationContext = new AnnotationConfigApplicationContext(TestConfig.class);
		ApplicationAwareTest applicationAwareTest = applicationContext.getBean(ApplicationAwareTest.class);
		System.out.println(applicationAwareTest.getCup());

	}
}