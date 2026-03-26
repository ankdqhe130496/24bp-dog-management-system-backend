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

    public final static String API_TRAINING = API_PREFIX + "/trainings";
    public final static String API_TRAINING_GRADE = API_TRAINING + "/grades";
    public final static String API_TRAINING_MAJOR = API_TRAINING + "/majors";
    public final static String API_TRAINING_COMPONENT = API_TRAINING + "/components";
    public final static String API_TRAINING_COMPONENT_WEIGHT = API_TRAINING_COMPONENT + "/weights";
    public final static String API_TRAINING_SEMESTER = API_TRAINING + "/semesters";
    public final static String API_TRAINING_SEMESTER_SUBJECT = API_TRAINING_SEMESTER + "/subjects";
    public final static String API_TRAINING_SUBJECT = API_TRAINING + "/subjects";
    public final static String API_TRAINING_SYLLABUS = API_TRAINING + "/syllabuses";
    public final static String API_TRAINING_TIMETABLE = API_TRAINING + "/timetables";

    //COMMON MESSAGE
    public final static String MESSAGE_TOKEN_INVALID = "Token invalid";
    public final static String MESSAGE_PERMISSIONS_DENIED = "Permission denied";
    public final static String MESSAGE_DATA_WRONG = "Request data was wrong";

    public final static String SECRET_KEY = "this_is_a_very_long_secret_key_at_least_32_bytes_long_ok";
    public final static long EXPIRATION = 3600000;
}
