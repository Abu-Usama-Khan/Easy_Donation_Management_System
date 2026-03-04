package com.example.easy_donation.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.security.PrivateKey;
import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "users")
@Data
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.DONOR;

    @Column(name="created_at", insertable = false, updatable = false)
    private Instant createdAt;

    @OneToMany(mappedBy = "createdBy")
    @JsonManagedReference
    private List<Causes> causes;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonManagedReference
    private List<UserAccountDetails> accountDetails;

    @OneToMany(mappedBy = "donor")
    @JsonManagedReference
    private List<DonationDetails> donations;
}
