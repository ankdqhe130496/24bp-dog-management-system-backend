package vn.edu.fpt.bdbp.authservice.util;

public class MessageConstants {

    // ==================== COMMON ====================
    public static final String INTERNAL_ERROR = "common.error.internal";

    // ==================== AUTH ====================
    public static final String AUTH_USERNAME_EXISTED = "auth.username.existed";
    public static final String AUTH_LOGIN_ACTION = "auth.login.action";
    public static final String AUTH_LOGOUT_ACTION = "auth.logout.action";
    public static final String AUTH_LOGOUT_SUCCESS = "auth.logout.success";
    public static final String AUTH_LOGIN_SUCCESS = "auth.login.success";
    public static final String AUTH_LOGOUT_FAIL = "auth.logout.fail";
    public static final String AUTH_LOGIN_FAIL = "auth.login.fail";
    public static final String AUTH_UNAUTHORIZED = "auth.unauthorized";


    // ==================== ROLE ====================
    public static final String ROLE_NOT_EXISTED = "role.not.existed";
    public static final String ROLE_CREATE_ACTION = "role.create.action";
    public static final String ROLE_CREATE_FAIL = "role.create.fail";
    public static final String ROLE_CREATE_SUCCESS = "role.create.success";
    public static final String ROLE_VIEW_LIST_SUCCESS = "role.view.list.success";
    public static final String ROLE_VIEW_ACTION = "role.view.action";
    public static final String ROLE_UPDATE_SUCCESS = "role.update.success";
    public static final String ROLE_UPDATE_ACTION = "role.update.action";
    public static final String ROLE_DELETE_SUCCESS = "role.delete.success";
    public static final String ROLE_DELETE_ACTION = "role.delete.action";
    public static final String ROLE_ASSIGN_PERMISSION_SUCCESS = "role.assign.permission.success";
    public static final String ROLE_ASSIGN_PERMISSION_ACTION = "role.assign.permission.action";

    // ==================== USER ====================
    public static final String USER_ASSIGN_ROLE_SUCCESS = "user.assign.role.success";
    public static final String USER_ASSIGN_ROLE_ACTION = "user.assign.role.action";
    public static final String USER_NOT_EXISTED = "user.not.existed";
    public static final String USER_UPDATE_SUCCESS = "user.update.success";
    public static final String USER_UPDATE_ACTION = "user.update.action";
    public static final String USER_ACTIVE_SUCCESS = "user.active.success";
    public static final String USER_DEACTIVE_SUCCESS = "user.deactive.success";
    public static final String USER_ACTIVE_ACTION = "user.active.action";
    public static final String USER_DEACTIVE_ACTION = "user.deactive.action";
    public static final String USER_REGISTER_SUCCESS = "user.register.success";
    public static final String USER_REGISTER_ACTION = "user.register.action";
    public static final String USER_VIEW_LIST_SUCCESS = "user.view.list.success";
    public static final String USER_VIEW_ACTION = "user.view.action";
    public static final String USER_VIEW_DASHBOARD_SUCCESS = "user.view.dashboard.success";

    // ==================== PERMISSION ====================
    public static final String PERMISSION_VIEW_LIST_SUCCESS = "permission.view.list.success";
    public static final String MESSAGE_PERMISSIONS_DENIED = "permission.access.deny";
    public static final String MESSAGE_TOKEN_INVALID = "token.invalid";

    // ==================== HISTORY ====================
    public static final String HISTORY_LOG_SUCCESS = "history.log.success";
}
