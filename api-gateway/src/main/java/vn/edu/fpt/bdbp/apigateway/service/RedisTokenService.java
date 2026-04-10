package vn.edu.fpt.bdbp.apigateway.service;

public interface RedisTokenService {

    boolean isTokenRevoked(String token);
}
