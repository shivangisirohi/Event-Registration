package com.ss.event.security;

import com.ss.event.model.MyUserDetails;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

//Spring Security does not know anything about your database MyUserDetails class.
//It only understands one thing: MyUserDetails

public class UserPrincipal implements UserDetails {
    private MyUserDetails user;

   public UserPrincipal(MyUserDetails user){
       this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
       String roleName = user.getRole().getRoleName();
        return Collections.singleton(new SimpleGrantedAuthority("ROLE"+roleName));
    }

    @Override
    public String getPassword() {
       return user.getPassword(); }

    @Override
    public String getUsername() {
       return user.getEmailId(); }// email is my login field

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return true; }

}
