package vn.edu.fpt.bdbp.trainningservice.util;

import jakarta.servlet.http.HttpServletRequest;
import vn.edu.fpt.bdbp.common.constants.ConfigConstants;

public class TrainingServiceUtil {
    public static String getUsername(HttpServletRequest request) {
        String user = request.getHeader(ConfigConstants.HEADER_X_USERNAME_KEY);
        return (user != null && !user.isBlank())
                ? user
                : ConfigConstants.ANONYMOUS;
    }
}
