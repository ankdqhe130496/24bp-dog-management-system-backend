package vn.edu.fpt.bdbp.trainningservice.service;
/**
 * CREATE BY: AnKDQHE130496
 * CREATE DATE:17/03/2026
 * UPDATE BY: AnKDQHE130496
 * UPDATE DATE: 17/03/2026
 */
public interface HistoryLogService {
    void log(String username, String action, String desc, Boolean success, String message);
}
