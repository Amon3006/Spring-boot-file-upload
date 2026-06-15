package com.bootmvc.firstbootmvc.controller;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.bootmvc.firstbootmvc.entity.User;

@Controller
public class loginController {

	@Autowired
	SessionFactory hibernateSessionFactory;

	@RequestMapping("/login")
	public void prepareUser(Model data) {
		User objUser = new User();
		data.addAttribute("objUser", objUser);
	}

	@RequestMapping("/authenticate")
	public ModelAndView autheticateUser(@ModelAttribute("objUser") User objUser) {
		try (Session hibernateSession = hibernateSessionFactory.openSession()) {
			User hiberUser = (User) hibernateSession.find(User.class, objUser.getUsername());
			if (hiberUser != null && hiberUser.getPassword().equals(objUser.getPassword()))
				return new ModelAndView("welcome", "message", "Welcome to first hibernate app");

			else
				return new ModelAndView("login", "message", "Invalid Username and password");
		}
	}
	
	
	
	


}
