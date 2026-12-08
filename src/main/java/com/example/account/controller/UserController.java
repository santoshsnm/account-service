package com.example.account.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api")
public class UserController {

	@GetMapping(path = "/home")
	public ResponseEntity<Object> getName() {
		
		return new ResponseEntity<>("<h1>Hii working fine</h1>",HttpStatus.OK);
	}
}
