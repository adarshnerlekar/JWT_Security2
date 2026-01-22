package com.SpringJWT4.Serivce;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.SpringJWT4.Repositry.UserRepositry;
import com.SpringJWT4.entity.User;

@Service
public class UserService 
{
	@Autowired
	UserRepositry userRepositry;
	
	@Autowired
	BCryptPasswordEncoder encoder;
	
	public User crateuser(User user)
	{
		 user.setRole("USER");
		 user.setPassword(encoder.encode(user.getPassword()));
		 User save = userRepositry.save(user);
		return save;
	}
  
	

	
}
