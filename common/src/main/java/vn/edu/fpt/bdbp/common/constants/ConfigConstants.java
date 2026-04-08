package vn.edu.fpt.bdbp.common.constants;

public interface ConfigConstants {
    String SECRET_KEY = "this_is_a_very_long_secret_key_at_least_32_bytes_long_ok";
    long EXPIRATION = 3600000;

    //TOKEN + HEADER
    String TOKEN_PREFIX = "Bearer ";
    String HEADER_X_AUTHORITIES_KEY = "X-Authorities";
    String HEADER_X_USERNAME_KEY = "X-Username";
    String AUTHORIZATION_KEY = "Authorization";

    String USERNAME_KEY = "username";
    String AUTHORITIES_KEY = "authorities";

    String ANONYMOUS = "anonymous";
    String APPLICATION_JSON = "application/json";
}
