package com.itp.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.itp.model.Car;
import com.itp.model.Engine;
import com.itp.model.Gear;

@Configuration
@ComponentScan(basePackages = "com.itp.model")
public class MyBeans1 {
	
	//cdi 
	@Bean(name="e1")
	public Engine getEngineByCDI() {
		Engine eng1 = new Engine("Manual",2000,2.0);//arg while creating object
		return eng1;
		
	}
	
	//Sdi 
	@Bean(name="e2")
	public Engine getEngineBySDI() {
		Engine eng2 = new Engine();
		//inserting via setmethod
		
		eng2.setEngineCC(750);
		eng2.setEngineType("Automatic");
		eng2.setLitre(1.5);
		return eng2;
		
	}
	
	//cdi 
	@Bean(name="g1")
		public Gear getGearByCDI() {
			Gear gear1 = new Gear("Automatic","Laxman", 8);//arg while creating object
			return gear1;
			
		}
	
	//sdi -> gear 
	
	@Bean(name="g2")
	public Gear getGearBySDI() {
		Gear gear2 = new Gear();
		//passing value or arg via set method
		gear2.setGearLever(6);
		gear2.setGearMfgName("Bhanupratabh");
		gear2.setGearType("Manual");
		
		return gear2;		
	}
	
	//CDI Car
	@Bean(name ="c1")
	public Car getCarByCDI() {
		Car car1 = new Car("Fortuner","Toyota",300.2);
		
		return car1;
	}
	
	//SDI car
	@Bean(name ="c2")
		public Car getCarBySDI() {
			Car car2 = new Car();
			car2.setManufName("Mahindra");
			car2.setModelName("Scorpio");
			car2.setPrice(200.0);
			return car2;
		}
	
	
	
	

}
