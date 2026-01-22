package com.SpringJWT4.Repositry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringJWT4.entity.User;

public interface UserRepositry  extends JpaRepository<User, Integer>
{
   Optional<User>findByusername(String username);
}
