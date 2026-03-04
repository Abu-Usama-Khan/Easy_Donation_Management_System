package com.example.easy_donation.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Entity
@Table(name = "user_account_details")
@Data
public class UserAccountDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="stripe_customer_id")
    private String stripeCustomerId;

    @Column(name="stripe_payment_method_id")
    private String stripePaymentMethodId;

    @Column(name="last4_digits")
    private int lastFourDigits;

    private String brand;

    @Column(name="created_at", insertable = false, updatable = false)
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private Users user;

}
