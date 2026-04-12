package vn.edu.fpt.bdbp.authservice.service;

import vn.edu.fpt.bdbp.authservice.dto.LoginRequest;
import vn.edu.fpt.bdbp.authservice.dto.RegisterRequest;
public interface  AuthService {
    String login(LoginRequest request);

    void register(RegisterRequest request);
    void logout(String token);
}
