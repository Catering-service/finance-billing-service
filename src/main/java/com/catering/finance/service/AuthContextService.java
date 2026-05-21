package com.catering.finance.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthContextService {
    public void requireRole(String rolesHeader, String requiredRole) {
        if (rolesHeader == null || !rolesHeader.contains(requiredRole)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }
}
