package vn.edu.fpt.bdbp.authservice.entity;

import jakarta.persistence.*;
import lombok.*;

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
}