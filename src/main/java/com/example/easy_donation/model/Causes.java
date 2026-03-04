package com.example.easy_donation.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "causes")
@Data
public class Causes {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String description;

    @Column(name="created_at", insertable = false, updatable = false)
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    @JsonBackReference
    private Users createdBy;

    @OneToMany(mappedBy = "cause", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<CauseAccountDetails> accountDetails;

    @OneToMany(mappedBy = "cause")
    @JsonManagedReference
    private List<DonationDetails> donations;
}
