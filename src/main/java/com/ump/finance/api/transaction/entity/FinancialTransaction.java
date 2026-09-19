package com.ump.finance.api.transaction.entity;

import com.ump.finance.api.organization.entity.Organization;
import com.ump.finance.api.payment.entity.MonthlyPayment;
import com.ump.finance.api.user.entity.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name= "financial_transactions")
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class FinancialTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TransactionType type;

    @Column(nullable = false, length = 100)
    private String category;

    @Column(nullable = false, precision = 10, scale = 2,
      check = @CheckConstraint(name = "chk_transaction_value", constraint = "value > 0")
    )
    private BigDecimal value;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, name = "transaction_date")
    private LocalDate transactionDate;

    @CreationTimestamp
    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name= "organization_id", nullable = false,
    foreignKey = @ForeignKey(name= "fk_transaction_organization")
    )
    private Organization organization;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "monthly_payment_id",
            foreignKey = @ForeignKey(name= "fk_transaction_payment"))
    private MonthlyPayment monthlyPayment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false,
            foreignKey = @ForeignKey(name = "fk_transaction_user")
    )
    private User createdBy;
}
