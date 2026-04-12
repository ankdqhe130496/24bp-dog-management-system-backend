package vn.edu.fpt.bdbp.authservice.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public interface JwtService {

    String generateToken(UserDetails userDetails);

    boolean isInvalid(String token);

    Date extractExpiration(String token);
    String extractJti(String token);
}