package com.SpringJWT4.Rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.SpringJWT4.Serivce.UserService;
import com.SpringJWT4.entity.User;

@RestController
public class UserRest 
{
	@Autowired
	UserService userService;

	@PostMapping("createuser")
	public ResponseEntity<User> createuser(@RequestBody User user)
	{
		User crateuser = userService.crateuser(user);
		return new ResponseEntity<User>(crateuser,HttpStatus.CREATED);
	}
	@GetMapping("user")
	public ResponseEntity<String> getuser()
	{
		String msg="Welcome to user Page";
		return new ResponseEntity<String>(msg,HttpStatus.CREATED);
	}
	
	@GetMapping("admin")
	public ResponseEntity<String> getadmin()
	{
		String msg="Welcome to admin Page";
		return new ResponseEntity<String>(msg,HttpStatus.CREATED);
	}
}
