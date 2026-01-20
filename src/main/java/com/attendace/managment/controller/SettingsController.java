package com.attendace.managment.controller;  
  import org.springframework.beans.factory.annotation.Autowired;
  import org.springframework.stereotype.Controller; 
  import org.springframework.ui.Model; 
  import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.attendace.managment.dto.DateTime;
import com.attendace.managment.model.UserEntity;
  import com.attendace.managment.service.LoginService;
 
  @Controller public class SettingsController { 
  @Autowired private LoginService loginservice;
  
  @GetMapping("/settings") 
  public String getdetails(@RequestParam String username,@RequestParam int roleid,Model m) {
	  UserEntity list=loginservice.getdetails(username);
	  m.addAttribute("Details",list);
	  m.addAttribute("username", username);
	  m.addAttribute("roleid",roleid);
  return "Settings"; 
  } 
  @PostMapping("/saveSettings")
  public String saveSettings(@RequestParam String username,@ModelAttribute UserEntity userentity) {
	  UserEntity list=loginservice.getdetails(username);
	  userentity.setUpdateddate(DateTime.nowDateTime());
	  loginservice.saveuser(userentity);
	  return "Login";
  }
  }
 