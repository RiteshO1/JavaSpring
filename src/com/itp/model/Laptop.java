package com.itp.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.stereotype.Component;

import com.itp.db.MySQLDBConnection;

@Component //it will use the default constructor of Laptop class
public class Laptop //implements InitializingBean,DisposableBean
{
	private int id;
	


	private String manufactur;
	private String model;
	private int ram;
	private double price;
	
	
	Connection connection ;
	PreparedStatement ps;
	
	
	public void saveLaptop() throws SQLException

	{

		String query="insert into laptop (id,manufactur,model,ram,price) values(?,?,?,?,?)";

		ps=connection.prepareStatement(query);

		

		ps.setInt(1, this.id);

		ps.setString(2, this.manufactur);

		ps.setString(3, this.model);
		
		ps.setInt(4,this.ram);
		
		ps.setDouble(5, this.price);
		

		

		int rows=ps.executeUpdate();

		

		if(rows>0)

		System.out.println(rows +" records Inserted");

		

		ps.close();

		connection.close();

	}
	public Laptop() {
		super();
	}
	
	
	public Laptop(int id,String manufactur, String model, int ram, double price) {
		super();
		this.id = id;
		this.manufactur = manufactur;
		this.model = model;
		this.ram = ram;
		this.price = price;
		
		System.out.println("Inside all args Constructor of Laptop");
	}

	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getManufactur() {
		return manufactur;
	}

	public void setManufactur(String manufactur) {
		this.manufactur = manufactur;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public int getRam() {
		return ram;
	}
	public void setRam(int ram) {
		this.ram = ram;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "Laptop [manufactur=" + manufactur + ", model=" + model + ", ram=" + ram + ", price=" + price + "]";
	}


	/*@Override
	public void destroy() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("Good night");
		
	}


	@Override
	public void afterPropertiesSet() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("Good Morning");
	}
	
	*/
	@PreDestroy
	public void xyz() throws SQLException {
		// TODO Auto-generated method stub
		
		System.out.println("Good night");
		ps.close();
		connection.close();
		
	}


	@PostConstruct
	public void abc() throws Exception {
		// TODO Auto-generated method stub
		connection = MySQLDBConnection.getDBConnection() ;
		System.out.println("Good Morning");
	}


}
