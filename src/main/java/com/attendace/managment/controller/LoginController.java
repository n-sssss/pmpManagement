package com.attendace.managment.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.attendace.managment.dto.DateTime;
import com.attendace.managment.dto.LoginDto;
import com.attendace.managment.model.LoginEntity;
import com.attendace.managment.model.RoleEntity;
import com.attendace.managment.model.UserEntity;
import com.attendace.managment.service.LoginService;
@Controller
public class LoginController {
	@Autowired
	private LoginService loginservice;
	
	//for login
	@GetMapping("/login")
	public String login() {
		return "Login";
	}
	
	@PostMapping("/dashboard")
	public String loginCheck(@RequestParam String username,@RequestParam String password,Model m) {
		UserEntity user=loginservice.getdetails(username);
		if(user==null){
			m.addAttribute("error", "User Not Found");
			return "Login";
		}
			if(user.getPassword().equals(password)) {
				loginservice.savelogin(username);
				List<LoginEntity> l=loginservice.getLogin(username);
				List<LoginDto> log=new ArrayList<LoginDto>();
				for(LoginEntity logs:l) {
			        LoginDto dto = new LoginDto();
			        dto.setLogin(DateTime.formatTime(logs.getLogin()));
			        dto.setDate(DateTime.formatDate(logs.getDate()));
			        dto.setLogout(DateTime.formatTime(logs.getLogout()));
			        log.add(dto);
				}
				m.addAttribute("log",log);
				m.addAttribute("username", username);
			    m.addAttribute("logintime", log.get(log.size() - 1)); 
				m.addAttribute("roleid", user.getRoleid());
				return "Dashboard";

			}
		
		
		m.addAttribute("error", "Password doesn't match");
		return "Login";
	}
	@GetMapping("/dashboard")
	public String dashboardSideBar(@RequestParam String username,@RequestParam String password,Model m) {
		UserEntity user=loginservice.getdetails(username);
		if(user==null) {
			m.addAttribute("error", "User Not Found");
			return "Login";
		}
			if(user.getPassword().equals(password)) {
				loginservice.savelogin(username);
				List<LoginEntity> l=loginservice.getLogin(username);
				List<LoginDto> log=new ArrayList<LoginDto>();
				for(LoginEntity logs:l) {
			        LoginDto dto = new LoginDto();
			        dto.setLogin(DateTime.formatTime(logs.getLogin()));
			        dto.setDate(DateTime.formatDate(logs.getDate()));
			        dto.setLogout(DateTime.formatTime(logs.getLogout()));
			        log.add(dto);
				}
				m.addAttribute("log",log);
				m.addAttribute("username", username);
			    m.addAttribute("logintime", log.get(log.size() - 1)); 
				m.addAttribute("roleid", user.getRoleid());
				return "Dashboard";

			}
		
		
		m.addAttribute("error", "Password doesn't match");
		return "Login";
	}	
	 //to set the log out time
    @PostMapping("/logout")
    public String logoutDetails(@RequestParam String username,Model m) {
    	System.out.println(username);
    	  loginservice.updateLogout(username);
    	return "redirect:/login";
    }
}
