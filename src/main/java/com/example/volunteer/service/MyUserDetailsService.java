package com.example.volunteer.service;

import com.example.volunteer.entity.User;
import com.example.volunteer.entity.UserPrincipal;
import com.example.volunteer.repository.UserRepo;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

       User user = repo.findByUsername(username);

       
       if(user == null){
           throw  new UsernameNotFoundException("username not found");
       }
       else{
           return new UserPrincipal(user);
       }

    }
}
