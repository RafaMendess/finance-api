package com.ump.finance.api.payment.entity;

import com.ump.finance.api.member.entity.Member;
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
@Table(name = "monthly_payments",
    uniqueConstraints = @UniqueConstraint(
            name = "uk_monthly_payment_member_month_year",
            columnNames = {"member_id", "month", "year"}
    )
)
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class MonthlyPayment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false,
            check = @CheckConstraint(name = "chk_monthly_payment_month",
            constraint = "month BETWEEN 1 AND 12"))
    private Integer month;

    @Column(nullable = false,
            check = @CheckConstraint(name="chk_monthly_payment_year",
                    constraint = "year >= 2000")
    )
    private Integer year;

    @Column(nullable = false, precision = 10, scale = 2,
            check = @CheckConstraint(name= "chk_monthly_payment_value",
                constraint = "value > 0"
            )
    )
    private BigDecimal value;

    @Column(nullable = false, name = "payment_date")
    private LocalDate paymentDate;

    @CreationTimestamp
    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registered_by", nullable = false,
            foreignKey = @ForeignKey(name= "fk_monthly_payment_user"))
    private User registeredBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="member_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_monthly_payment_member"))
    private Member member;

}
