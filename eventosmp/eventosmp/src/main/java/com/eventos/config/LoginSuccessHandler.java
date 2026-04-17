package com.eventos.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Collection;

@Component
public class LoginSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        for (GrantedAuthority authority : authorities) {
            String rol = authority.getAuthority();

            if ("ROLE_ADMIN".equals(rol)) {
                response.sendRedirect("/usuarios");
                return;
            }

            if ("ROLE_ORGANIZADOR".equals(rol)) {
                response.sendRedirect("/eventos");
                return;
            }

            if ("ROLE_CLIENTE".equals(rol)) {
                response.sendRedirect("/eventos");
                return;
            }
        }

        response.sendRedirect("/");
    }
}