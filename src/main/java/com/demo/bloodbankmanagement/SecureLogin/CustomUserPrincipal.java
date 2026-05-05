package com.demo.bloodbankmanagement.SecureLogin;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

public class CustomUserPrincipal extends User {

	private final Integer userId; // The primary key from your userlogin table

    public CustomUserPrincipal(String username, String password, 
                               Collection<? extends GrantedAuthority> authorities, Integer userId) {
        super(username, password, authorities);
        this.userId = userId;
    }

    public Integer getCUserId() {
        return userId;
    }
}
