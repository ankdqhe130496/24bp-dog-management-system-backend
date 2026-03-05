package vn.edu.fpt.bdbp.authservice.service;

import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;

@Service
public interface RoleService {
    RoleEntity findRoleById(Long id);
}
