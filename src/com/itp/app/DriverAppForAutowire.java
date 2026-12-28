package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Car;
import com.itp.model.Engine;
import com.itp.model.Gear;

public class DriverAppForAutowire {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/MyBeans.xml");
		
		Car cr3 =(Car)beanFactory.getBean("c3");
		System.out.println(cr3);
		cr3.startCar();//null pointer exception
		
		
		
		
		
		
	}

}
