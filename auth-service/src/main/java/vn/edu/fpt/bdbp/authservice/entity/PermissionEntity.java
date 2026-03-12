package vn.edu.fpt.bdbp.authservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
/**
 * CREATE BY: AnKDQ
 * CREATE DATE: 25/01/2026
 * UPDATE BY: ANKDQ
 * UPDATE DATE: 06/02/2026
 */
@Entity
@Table(name = "24bp_dms_permissions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PermissionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name; // USER_CREATE, USER_DELETE

    /**
     * Ví dụ: LIVESTOCK, TRAINING, VET
     */
    @Column(nullable = false, length = 50)
    private String category;

    /**
     * Ví dụ: VIEW, CREATE, UPDATE, DELETE
     */
    @Column(nullable = false, length = 20)
    private String action;

    @Column(length = 255)
    private String description;

    @JsonIgnore
    @ManyToMany(mappedBy = "permissions")
    private Set<RoleEntity> roles = new HashSet<>();
}