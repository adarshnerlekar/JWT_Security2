package com.SpringJWT4.Sequrity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.SpringJWT4.Serivce.JWTFIlter;
import com.SpringJWT4.Serivce.UserDetails;

@Configuration
@EnableWebSecurity
public class AppSecurity 
{
	@Autowired
	UserDetails UserDetails;
	@Autowired
	JWTFIlter JWTFilter;
	
	@Bean
	public BCryptPasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	 @Bean
	    public AuthenticationManager authenticationManager(
	            AuthenticationConfiguration authenticationConfiguration
	    ) throws Exception {
	        return authenticationConfiguration.getAuthenticationManager();
	    }
	
	@Bean
	public DaoAuthenticationProvider provider()
	{
		DaoAuthenticationProvider auth=new DaoAuthenticationProvider(UserDetails);
		auth.setPasswordEncoder(encoder());
		return auth;
	}
	
	
	@Bean
	public SecurityFilterChain Security(HttpSecurity http)
	{
		http.csrf(csrf->csrf.disable());
		http.authorizeHttpRequests(auth->{
			
			auth.requestMatchers("/user").hasRole("USER");
			auth.requestMatchers("/admin").hasRole("ADMIN");
			auth.requestMatchers("/createuser").permitAll();
			auth.requestMatchers("/authenticate").permitAll();
			
		}).httpBasic(Customizer.withDefaults()).formLogin(form->form.permitAll()).addFilterBefore(JWTFilter,
                UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}

}
