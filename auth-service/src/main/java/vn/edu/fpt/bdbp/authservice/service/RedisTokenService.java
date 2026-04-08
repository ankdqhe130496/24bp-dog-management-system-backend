package vn.edu.fpt.bdbp.authservice.service;

public interface RedisTokenService {

    void revokeToken(String token);
}