package com.attendace.managment.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MailSendRecieveController {
	@PostMapping("/mail")
	public String sendmail(@RequestParam String username) {
		return "MailSend";
	}

}
