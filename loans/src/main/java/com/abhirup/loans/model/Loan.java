package com.abhirup.loans.model;

import com.abhirup.loans.constant.LoanType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@Table(
    name = "loans",
    indexes = {
        @Index(columnList = "mobile_no"),
        @Index(columnList = "loan_no")
    }
)
public class Loan extends BaseEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer loanId;

    @Column(nullable = false, unique = true) // one loan per mobile no
    private String mobileNo;

    @Column(nullable = false, unique = true)
    private String loanNo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanType loanType;

    @Column(nullable = false)
    private Integer totalLoan;

    @Column(nullable = false)
    private Integer amountPaid;

    @Column(nullable = false)
    private Integer outstandingAmount;

    // this not a good solution because lifecycle hooks only trigger right before the data 
    // is sent to the database. This creates a period where your Java object is "lying" to you.
    // @PrePersist
    // @PreUpdate
    // private void calculateOutStandingAmount() {
    //     if (totalLoan != null && amountPaid != null && amountPaid <= totalLoan)
    //         outstandingAmount = totalLoan - amountPaid;
    // }
}
