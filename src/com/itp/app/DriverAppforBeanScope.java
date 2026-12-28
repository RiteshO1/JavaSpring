package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Car;
import com.itp.model.Engine;
import com.itp.model.Gear;

public class DriverAppforBeanScope {
	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/MyBeans.xml");
		System.out.println("Hi");
		Engine eng1 = (Engine)beanFactory.getBean("e1");
		
		System.out.println(eng1);
		
     Engine eng2 = (Engine)beanFactory.getBean("e1");
		
		System.out.println(eng1);
		System.out.println(eng1 == eng2);
		
		
		
	}

}
/*
  inside all args
  hi
  petrol 2500 2.5
  petrol 2500 2.5
  true */

/*
hi
 inside all args
 petrol 2500 2.5
 inside all args
 petrol 2500 2.5
 false*/
 
