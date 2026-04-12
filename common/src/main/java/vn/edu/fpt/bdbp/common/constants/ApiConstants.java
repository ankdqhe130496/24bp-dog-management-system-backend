package vn.edu.fpt.bdbp.common.constants;

public class ApiConstants {
    public static final String API_PREFIX = "/api/v1";

    public static final String API_USER = API_PREFIX + "/users";
    public static final String API_AUTH = API_PREFIX + "/auth";
    public static final String API_USER_ROLE = API_USER + "/roles";
    public static final String API_USER_PERMISSION = API_USER + "/permissions";
    public static final String API_USER_HISTORY = API_USER + "/histories";

    public static final String API_UNIT = API_PREFIX + "/units";
    public static final String API_UNIT_HISTORY = API_UNIT + "/histories";

    public static final String API_TRAINING = API_PREFIX + "/trainings";
    public static final String API_TRAINING_GRADE = API_TRAINING + "/grades";
    public static final String API_TRAINING_MAJOR = API_TRAINING + "/majors";
    public static final String API_TRAINING_SEMESTER = API_TRAINING + "/semesters";
    public static final String API_TRAINING_SUBJECT = API_TRAINING + "/subjects";
    public static final String API_TRAINING_SYLLABUS = API_TRAINING + "/syllabuses";
    public static final String API_TRAINING_TIMETABLE = API_TRAINING + "/timetable";
    public static final String API_TRAINING_CLASS = API_TRAINING + "/classes";
}
