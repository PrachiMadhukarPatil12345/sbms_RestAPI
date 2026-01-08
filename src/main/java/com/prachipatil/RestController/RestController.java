package com.prachipatil.RestController;

import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.web.bind.annotation.RestController
public class RestController
{
	@GetMapping("/welcome")             // get, post, put,delete, patch  Note: /welcome is called endpoint
	public String welcome()
	{
		return "Welcome we Are lerning REST API";
	}
	
	
//	public Student getStudentById(int id)
//	{
//		
//	}
	

}
