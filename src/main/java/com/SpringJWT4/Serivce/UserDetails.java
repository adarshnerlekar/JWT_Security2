package com.SpringJWT4.Serivce;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.SpringJWT4.Repositry.UserRepositry;
import com.SpringJWT4.entity.User;
@Service
public class UserDetails  implements UserDetailsService
{
	@Autowired
	UserRepositry userRepositry;

	@Override
	public org.springframework.security.core.userdetails.UserDetails loadUserByUsername(String username)
			throws UsernameNotFoundException {
		
		Optional<User> byusername = userRepositry.findByusername(username);
		
		if(byusername.isPresent())
		{
			User user = byusername.get();
			
			return org.springframework.security.core.userdetails.User.withUsername(username)
					.password(user.getPassword())
					.roles(user.getRole())
					.build();
		}
		
		throw new UsernameNotFoundException(username);
	}

}
