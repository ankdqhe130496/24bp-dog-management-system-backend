package vn.edu.fpt.bdbp.common.constants;

/**
 *
 * CREATE BY: AnKDQ
 * CREATE DATE: 06/02/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 *  *
 */
public interface MessageConstants {

    // ==================== COMMON ====================
    String INTERNAL_ERROR = "common.error.internal";

    // ==================== AUTH ====================
    String AUTH_USERNAME_EXISTED = "auth.username.existed";
    String AUTH_LOGIN_ACTION = "auth.login.action";
    String AUTH_LOGOUT_ACTION = "auth.logout.action";
    String AUTH_LOGOUT_SUCCESS = "auth.logout.success";
    String AUTH_LOGIN_SUCCESS = "auth.login.success";
    String AUTH_LOGOUT_FAIL = "auth.logout.fail";
    String AUTH_LOGIN_FAIL = "auth.login.fail";

    // ==================== ROLE ====================
    String ROLE_NOT_EXISTED = "role.not.existed";
    String ROLE_CREATE_ACTION = "role.create.action";
    String ROLE_CREATE_FAIL = "role.create.fail";
    String ROLE_CREATE_SUCCESS = "role.create.success";
    String ROLE_VIEW_LIST_SUCCESS = "role.view.list.success";
    String ROLE_VIEW_ACTION = "role.view.action";
    String ROLE_UPDATE_SUCCESS = "role.update.success";
    String ROLE_UPDATE_ACTION = "role.update.action";
    String ROLE_DELETE_SUCCESS = "role.delete.success";
    String ROLE_DELETE_ACTION = "role.delete.action";
    String ROLE_ASSIGN_PERMISSION_SUCCESS = "role.assign.permission.success";
    String ROLE_ASSIGN_PERMISSION_ACTION = "role.assign.permission.action";

    // ==================== USER ====================
    String USER_ASSIGN_ROLE_SUCCESS = "user.assign.role.success";
    String USER_ASSIGN_ROLE_ACTION = "user.assign.role.action";
    String USER_NOT_EXISTED = "user.not.existed";
    String USER_EXISTED = "user.existed";
    String USER_UPDATE_SUCCESS = "user.update.success";
    String USER_UPDATE_ACTION = "user.update.action";
    String USER_ACTIVE_SUCCESS = "user.update.status.success";
    String USER_DEACTIVE_SUCCESS = "user.update.status.success";
    String USER_ACTIVE_ACTION = "user.active.action";
    String USER_DEACTIVE_ACTION = "user.deactive.action";
    String USER_REGISTER_SUCCESS = "user.register.success";
    String USER_REGISTER_ACTION = "user.register.action";
    String USER_VIEW_LIST_SUCCESS = "user.view.list.success";
    String USER_VIEW_ACTION = "user.view.action";
    String USER_VIEW_DASHBOARD_SUCCESS = "user.view.dashboard.success";

    // ==================== PERMISSION ====================
    String PERMISSION_VIEW_LIST_SUCCESS = "permission.view.list.success";
    String MESSAGE_PERMISSIONS_DENIED = "permission.acces.deny";
    String MESSAGE_TOKEN_INVALID = "token.invalid";
}
