package vn.edu.fpt.bdbp.common.constants;

public interface ApiConstants {
    String API_PREFIX = "/api/v1";

    String API_USER = API_PREFIX + "/users";
    String API_AUTH = API_PREFIX + "/auth";
    String API_USER_ROLE = API_USER + "/roles";
    String API_USER_PERMISSION = API_USER + "/permissions";
    String API_USER_HISTORY = API_USER + "/histories";

    String API_UNIT = API_PREFIX + "/units";
    String API_UNIT_HISTORY = API_UNIT + "/histories";

    String API_TRAINING = API_PREFIX + "/trainings";
    String API_TRAINING_GRADE = API_TRAINING + "/grades";
    String API_TRAINING_MAJOR = API_TRAINING + "/majors";
    String API_TRAINING_SEMESTER = API_TRAINING + "/semesters";
    String API_TRAINING_SUBJECT = API_TRAINING + "/subjects";
    String API_TRAINING_SYLLABUS = API_TRAINING + "/syllabuses";
    String API_TRAINING_TIMETABLE = API_TRAINING + "/timetable";
}
