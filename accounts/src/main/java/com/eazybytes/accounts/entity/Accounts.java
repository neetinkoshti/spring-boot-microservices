package com.eazybytes.accounts.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity 
@Table (name = "accounts")
@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString 
public class Accounts extends BaseEntity {

    @Id
    @Column (name = "account_number", nullable = false)
    private Long accountNumber;

    @Column (name = "customer_id", nullable = false)
    private Long customerId;

    @Column (name = "account_type", nullable = false)
    private String accountType;

    @Column (name = "branch_address", nullable = false)
    private String branchAddress;


}
