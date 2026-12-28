package com.itp.app;

import java.sql.SQLException;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Car;
import com.itp.model.Engine;
import com.itp.model.Gear;
import com.itp.model.Laptop;

public class DriverAppforBeanLC {
	public static void main(String[] args) throws SQLException {
		ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/MyBeans.xml");
		System.out.println("Hi");
		
		Laptop laptop1 = (Laptop)beanFactory.getBean("l1");
		laptop1.saveLaptop();
		
		System.out.println(laptop1);
		
		
		beanFactory.close();
		Runtime.getRuntime().gc();
		
		
	}

}

