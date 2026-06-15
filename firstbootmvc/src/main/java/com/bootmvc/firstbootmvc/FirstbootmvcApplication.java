package com.bootmvc.firstbootmvc;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

import com.bootmvc.firstbootmvc.entity.User;

@SpringBootApplication
@EntityScan(basePackages={"com.bootmvc.firstbootmvc.entity","com.bootmvc.firstbootmvc.controller"})
public class FirstbootmvcApplication implements CommandLineRunner {

	@Autowired
	SessionFactory hibernateSessionFactory;
	
	
	public static void main(String[] args) {
		SpringApplication.run(FirstbootmvcApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		try(Session hibernateSession = hibernateSessionFactory.openSession()){
			User objUser = (User) hibernateSession.find(User.class,"aman");
			if(objUser != null) {
				System.out.print(objUser);
			}
			
			else {
			System.out.println("No such user found");}
		}
	 System.out.println("working fine");
		
	}

}
