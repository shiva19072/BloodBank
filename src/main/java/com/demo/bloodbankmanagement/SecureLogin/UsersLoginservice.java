package com.demo.bloodbankmanagement.SecureLogin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.demo.bloodbankmanagement.Users.Users;
import com.demo.bloodbankmanagement.Users.UsersRepository;

@Service
public class UsersLoginservice implements UserDetailsService{

	@Autowired
	private UsersRepository usersrepository;

	@Override
	public UserDetails loadUserByUsername(String input) throws UsernameNotFoundException {
		// Fetch user by username or email
		Users users = usersrepository.findByIdentifier(input);
		if (users == null) {
            throw new UsernameNotFoundException("User not found with: " + input);
        }
		// Convert the user's role into a Spring Authority
		var authorities = AuthorityUtils.createAuthorityList("ROLE_" + users.getUsertype().toUpperCase());
		
		return new CustomUserPrincipal(
	            users.getUsername(),
	            users.getPassword(),
	            authorities,
	            users.getUserid() // This is the ID you'll use as a Foreign Key
	        );
	}
	
	
}
