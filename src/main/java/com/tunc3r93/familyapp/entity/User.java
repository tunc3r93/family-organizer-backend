package com.tunc3r93.familyapp.entity;

import com.tunc3r93.familyapp.enums.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String email;
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;
}
