package com.itp.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.itp.config.MyBeans1;
import com.itp.model.Car;
import com.itp.model.Engine;
import com.itp.model.Gear;
import com.itp.model.Laptop;

public class DriverAppForJava1 {
	public static void main(String[] args) {
		ApplicationContext beanFactory = new AnnotationConfigApplicationContext(MyBeans1.class);
		
		//Testing CDI 1st
		Engine engine1 = beanFactory.getBean("e1",Engine.class);
		System.out.println(engine1);
		
		//Testing SDI engine here              name   
		Engine engine2 =  beanFactory.getBean("e2",Engine.class);
		System.out.println(engine2); //o/p of engine2
		
		//Tesing CDI for gear bean
		Gear ge1 = beanFactory.getBean("g1",Gear.class);
		System.out.println(ge1);
		
		//Testing SDI 
		Gear ge2 = beanFactory.getBean("g2",Gear.class);
		System.out.println(ge2);
		
		
		//Testing for CDI of car 
		Car carr1 =  beanFactory.getBean("c1",Car.class);
		System.out.println(carr1);
		carr1.startCar();
		
		//Testing for SDI of car 
		Car carr2 =  beanFactory.getBean("c2",Car.class);
		System.out.println(carr2);
		carr2.startCar();
		
		
		//Laptop without creating or setting bean
		//using @Component , the ioc will use the laptop class default constructor and set null or 0 
		
		Laptop lapy =  beanFactory.getBean(Laptop.class);
		System.out.println(lapy);
		
		
	}
	
	

}
