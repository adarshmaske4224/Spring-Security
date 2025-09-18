package springsecurity.SpringSecurity.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import springsecurity.SpringSecurity.Entity.User;
import springsecurity.SpringSecurity.Repo.UserRepo;

import java.util.Collections;
import java.util.Optional;
@Component
public class CustomUserDetailService implements UserDetailsService{

    @Autowired
    UserRepo userRepo;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> byUsername = userRepo.findByUsername(username);
        if(byUsername.isPresent()){
            User user = byUsername.get();
            System.out.println(user.getPassword());
            return org.springframework.security.core.userdetails.User
                    .withUsername(user.getUsername())
                    .password(user.getPassword())
                    .authorities(Collections.emptyList())
                    .build();
        }
        return null;                // execption handle karaych
    }


}
