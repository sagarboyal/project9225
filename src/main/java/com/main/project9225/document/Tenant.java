package com.main.project9225.document;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "tenants")
public class Tenant {
    @Id
    private String id;

    private String organization;

    @Indexed(unique = true)
    private String email;

    private String name;
    private String password;

    private Role role;

    private Instant createdAt;
    private Instant updatedAt;

    public Tenant(String id, String organization, String email, String name, String password, Role role) {
        this.id = id;
        this.organization = organization;
        this.email = email;
        this.name = name;
        this.password = password;
        this.role = role;
    }
}

