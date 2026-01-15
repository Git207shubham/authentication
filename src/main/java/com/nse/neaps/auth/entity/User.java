package com.nse.neaps.auth.entity;

import com.nse.neaps.auth.BooleanToNumberConverter;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "auth_users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;

    private String password;

    private String role;

    @Column(name = "is_active")
    @Convert(converter = BooleanToNumberConverter.class)
    private Boolean isActive;

    public boolean isActive() {
        return Boolean.TRUE.equals(isActive);
    }
}
