package vn.edu.fpt.bdbp.authservice.util;

import jakarta.servlet.http.HttpServletRequest;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;

public class AuthServiceUtil {

    public static String getUsername(HttpServletRequest request) {
        String user = request.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
        return (user != null && !user.isBlank())
                ? user
                : ConfigConstants.ANONYMOUS;
    }
}
