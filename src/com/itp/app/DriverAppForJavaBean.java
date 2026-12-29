/*
 * package com.itp.app;
 * 
 * import org.springframework.context.ApplicationContext; import
 * org.springframework.context.annotation.AnnotationConfigApplicationContext;
 * 
 * import com.itp.config.MyBeans; import com.itp.model.Car; import
 * com.itp.model.Engine; import com.itp.model.Gear; import com.itp.model.Laptop;
 * 
 * public class DriverAppForJavaBean {
 * 
 * public static void main(String[] args) { ApplicationContext beanFactory = new
 * AnnotationConfigApplicationContext(MyBeans.class);
 * 
 * Engine engine1=beanFactory.getBean("e1",Engine.class); //pass method name as
 * parameter System.out.println(engine1);
 * 
 * //--add-opens java.base/java.lang=ALL-UNNAMED inside runconfig //sdi Engine
 * e2=beanFactory.getBean("e2",Engine.class); //pass method name as parameter
 * System.out.println(e2);
 * 
 * //cdi Gear gear1 =beanFactory.getBean("g1",Gear.class); //pass method name as
 * parameter System.out.println(gear1);
 * 
 * //sdi Gear gear2 =beanFactory.getBean("g2",Gear.class); //pass method name as
 * parameter System.out.println(gear2);
 * 
 * Car car1 =beanFactory.getBean("c1",Car.class); //pass method name as
 * parameter System.out.println(car1); car1.startCar();
 * 
 * Laptop lap1 =beanFactory.getBean(Laptop.class); //pass method name as
 * parameter System.out.println(lap1); //bean
 * 
 * 
 * 
 * }
 * 
 * }
 */