package vn.edu.fpt.bdbp.authservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 16/03/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 16/03/2026
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DashboardResponse {

    private long totalUsers;
    private long activeUsers;
    private long inactiveUsers;
    private long adminUsers;
    private long totalRoles;
}