package com.eazybytes.accounts.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity 
@Table (name = "customer")
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString 
public class Customer extends BaseEntity {

    @Id 
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @Column (name = "customer_id", nullable = false)
    private Long customerId;

    @Column (name = "name", nullable = false)
    private String name;

    @Column (name = "email", nullable = false)
    private String email;

    @Column (name = "mobile_number", nullable = false)
    private String mobileNumber;

}
