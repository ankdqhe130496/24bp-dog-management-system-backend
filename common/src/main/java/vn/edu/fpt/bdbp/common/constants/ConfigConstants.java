package vn.edu.fpt.bdbp.common.constants;

public class ConfigConstants {
    public static final String SECRET_KEY = "this_is_a_very_long_secret_key_at_least_32_bytes_long_ok";
    public static final long EXPIRATION = 3600000;

    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_X_AUTHORITIES_KEY = "X-Authorities";
    public static final String HEADER_X_USERNAME_KEY = "X-Username";
    public static final String AUTHORIZATION_KEY = "Authorization";

    public static final String USERNAME_KEY = "username";
    public static final String AUTHORITIES_KEY = "authorities";

    public static final String ANONYMOUS = "anonymous";
    public static final String APPLICATION_JSON = "application/json";
}
