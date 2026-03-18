package vn.edu.fpt.bdbp.common.constants;

/**
 *
 * CREATE BY: AnKDQ
 * CREATE DATE: 06/02/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 *  *
 */
public class CommonConstants {

    //TOKEN + HEADER
    public final static String TOKEN_PREFIX = "Bearer ";
    public final static String HEADER_X_AUTHORITIES_KEY = "X-Authorities";
    public final static String HEADER_X_USERNAME_KEY = "X-Username";
    public final static String AUTHORIZATION_KEY = "Authorization";

    public final static String USERNAME_KEY = "username";
    public final static String AUTHORITIES_KEY = "authorities";
    public final static String ROLE_KEY = "role";

    //API
    public final static String API_PREFIX = "/api/v1";

    public final static String API_USER = API_PREFIX + "/users";
    public final static String API_AUTH = API_PREFIX + "/auth";
    public final static String API_USER_ROLE = API_USER + "/roles";
    public final static String API_USER_PERMISSION = API_USER + "/permissions";
    public final static String API_USER_HISTORY = API_USER + "/histories";

    public final static String API_UNIT = API_PREFIX + "/units";
    public final static String API_UNIT_HISTORY = API_UNIT + "/histories";

    //COMMON MESSAGE
    public final static String MESSAGE_TOKEN_INVALID = "Token invalid";
    public final static String MESSAGE_PERMISSIONS_DENIED = "Permission denied";
    public final static String MESSAGE_DATA_WRONG = "Request data was wrong";
}
