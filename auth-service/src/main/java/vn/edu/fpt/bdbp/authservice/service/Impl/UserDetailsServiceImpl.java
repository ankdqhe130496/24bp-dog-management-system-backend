package vn.edu.fpt.bdbp.authservice.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import vn.edu.fpt.bdbp.authservice.entity.RoleEntity;
import vn.edu.fpt.bdbp.authservice.entity.UserEntity;
import vn.edu.fpt.bdbp.authservice.repository.UserRepository;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        log.info("loadUserByUsername start " + username);
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
            log.warn("[AUTH] User not found: {}", username);
            return new UsernameNotFoundException("User not found");
        });
        log.info(user.getUsername());
        Set<GrantedAuthority> authorities = new HashSet<>();

        RoleEntity role = user.getRole();
        if (role != null) {
            // ROLE_
            authorities.add(
                    new SimpleGrantedAuthority("ROLE_" + role.getName())
            );
            log.info(role.getName());
            // permissions
            role.getPermissions().forEach(p ->
                    authorities.add(
                            new SimpleGrantedAuthority(p.getName())
                    )
            );
        }

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.isEnabled(),
                true,
                true,
                true,
                authorities
        );
    }
}
