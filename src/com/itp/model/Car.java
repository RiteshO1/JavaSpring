package com.itp.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Car {
	
	private String modelName;
	private String manufName;
	private double price;
	
	@Autowired
	@Qualifier("e1")
	private Engine engine;
	@Autowired
	@Qualifier("g1")
	private Gear gear;
	
	
	public Car(String modelName, String manufName, double price, Engine engine, Gear gear) {
		super();
		this.modelName = modelName;
		this.manufName = manufName;
		this.price = price;
		this.engine = engine;
		this.gear = gear;
	}
	
	public Car(String modelName, String manufName, double price) {
		super();
		this.modelName = modelName;
		this.manufName = manufName;
		this.price = price;
		
	}
	
	
	public Car() {
		super();
	}

	public String getModelName() {
		return modelName;
	}

	public void setModelName(String modelName) {
		this.modelName = modelName;
	}

	public String getManufName() {
		return manufName;
	}

	public void setManufName(String manufName) {
		this.manufName = manufName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public Engine getEngine() {
		return engine;
	}

	public void setEngine(Engine engine) {
		this.engine = engine;
	}

	public Gear getGear() {
		return gear;
	}

	public void setGear(Gear gear) {
		this.gear = gear;
	}

	@Override
	public String toString() {
		return "Car [modelName=" + modelName + ", manufName=" + manufName + ", price=" + price + ", engine=" + engine
				+ ", gear=" + gear + "]";
	}
	
	public void startCar() {
		this.engine.startEngine();
	}
	

}
