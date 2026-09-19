package com.ump.finance.api.orgConfig.entity;

import com.ump.finance.api.organization.entity.Organization;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "organization_configs", uniqueConstraints =
@UniqueConstraint(name = "uk_config_org_year",
        columnNames = {"organization_id", "year"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false,
            check = @CheckConstraint(name = "chk_config_year",
            constraint = "year >= 2000"))
    private Integer year;

    @Column(name = "initial_balance",nullable = false, precision = 10, scale = 2)
    private BigDecimal initialBalance;

    @CreationTimestamp
    @Column(name = "created_at",nullable = false)
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id",nullable = false,
            foreignKey = @ForeignKey(name="fk_config_organization"))
    private Organization organization;
}
