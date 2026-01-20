package com.attendace.managment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.attendace.managment.model.RoleEntity;
import com.attendace.managment.model.UserEntity;
import com.attendace.managment.service.LoginService;
@Controller
public class RegistrationController {
	@Autowired
	private LoginService loginservice;
	//for registration
		@GetMapping("/register")
		public String register() {
			return "RegisterForm";
		}
		@PostMapping("/register")
		public String getregdet(@ModelAttribute UserEntity userEntity,Model m,@RequestParam String role) {
			List<RoleEntity> l=loginservice.getroleid();
			for(RoleEntity i:l) {
				if(role.equalsIgnoreCase(i.getRolename())) {
					userEntity.setRoleid(i.getRoleid());
				}
			}
			loginservice.saveuser(userEntity);
			return "redirect:/login";
			}	
}