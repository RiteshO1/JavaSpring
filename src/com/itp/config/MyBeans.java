/*
 * package com.itp.config;
 * 
 * import org.springframework.context.annotation.Bean; import
 * org.springframework.context.annotation.ComponentScan; import
 * org.springframework.context.annotation.Configuration;
 * 
 * import com.itp.model.Car; import com.itp.model.Engine; import
 * com.itp.model.Gear;
 * 
 * @Configuration
 * 
 * @ComponentScan(basePackages = "com.itp.model") public class MyBeans {
 * 
 * @Bean(name = "e1") public Engine getEngineByCDI() { Engine e1 = new
 * Engine("Manual", 2000, 2.0); return e1;
 * 
 * 
 * }
 * 
 * // Setter-based bean creation (SDI)
 * 
 * @Bean(name = "e2") public Engine getEngineBySDI() {
 * 
 * Engine e2 = new Engine();
 * 
 * e2.setEngineType("Automatic"); e2.setEngineCC(1500); e2.setLitre(1.5);
 * 
 * return e2; }
 * 
 * 
 * @Bean(name = "g1") public Gear getGearByCDI() { Gear g1 = new
 * Gear("Automatic", "Vishal", 8); return g1;
 * 
 * 
 * }
 * 
 * // Setter-based bean creation (SDI)
 * 
 * @Bean(name = "g2",initMethod ="abc" ) public Gear getGearBySDI() {
 * 
 * Gear g2 = new Gear();
 * 
 * g2.setGearLever(10); g2.setGearMfgName("Suhsant"); g2.setGearType("Manual");
 * 
 * return g2; }
 * 
 * @Bean(name = "c1") public Car getCarByCDI() { Car car1 = new
 * Car("Innova","Toyota", 300.0); return car1;
 * 
 * 
 * }
 * 
 * 
 * 
 * 
 * }
 */