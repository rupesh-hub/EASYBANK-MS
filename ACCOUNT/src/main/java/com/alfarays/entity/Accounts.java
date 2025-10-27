package com.alfarays.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name="accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Accounts extends BaseEntity {

    @Id
    @Column(name="account_number")
    private Long accountNumber;

    private Long customerId;

    private String accountType;
    private String branchAddress;

}
