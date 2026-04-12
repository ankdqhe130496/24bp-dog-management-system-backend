package vn.edu.fpt.bdbp.authservice.service;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.entity.PermissionEntity;

import java.util.List;

@Service
public interface PermissionService {
    List<PermissionEntity> getAllPermissions();
}
