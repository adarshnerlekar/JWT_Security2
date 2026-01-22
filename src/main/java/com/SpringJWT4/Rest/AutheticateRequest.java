package com.SpringJWT4.Rest;

import org.springframework.web.bind.annotation.RestController;

import lombok.Data;

@RestController
@Data
public class AutheticateRequest 
{
   private String username;
	
	private String password;  

}
