package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Car;
import com.itp.model.Engine;
import com.itp.model.Gear;

public class DriverApp {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/MyBeans.xml");
		
		Engine eng1 = (Engine)beanFactory.getBean("e1");
		
		System.out.println(eng1);
		
		
    Engine eng2 = (Engine)beanFactory.getBean("e2");
		
		System.out.println(eng2);
		
		
		
		Gear ge1 = (Gear)beanFactory.getBean("g1");
		System.out.println(ge1);
		
		Gear ge2 = (Gear)beanFactory.getBean("g2");
		System.out.println(ge2);
		
		Car cr1 =(Car)beanFactory.getBean("c1");
		System.out.println(cr1);
		
		Car cr2 =(Car)beanFactory.getBean("c2");
		System.out.println(cr2);
		cr1.startCar();
		
		Car cr3 =(Car)beanFactory.getBean("c3");
		System.out.println(cr3);
		cr3.startCar();//null pointer exception
		
		
		
		
		
	}

}
