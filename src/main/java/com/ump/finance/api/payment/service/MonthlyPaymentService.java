package com.ump.finance.api.payment.service;

import com.ump.finance.api.common.exceptions.ConflictException;
import com.ump.finance.api.common.exceptions.NotFoundException;
import com.ump.finance.api.common.exceptions.UnauthorizedException;
import com.ump.finance.api.member.repository.MemberRepository;
import com.ump.finance.api.organization.repository.OrganizationRepository;
import com.ump.finance.api.payment.dto.MonthlyPaymentRequest;
import com.ump.finance.api.payment.dto.MonthlyPaymentResponse;
import com.ump.finance.api.payment.dto.PaymentFilter;
import com.ump.finance.api.payment.dto.UpdateMonthlyPaymentRequest;
import com.ump.finance.api.payment.entity.MonthlyPayment;
import com.ump.finance.api.payment.mapper.MonthlyPaymentMapper;
import com.ump.finance.api.payment.repository.MonthlyPaymentRepository;
import com.ump.finance.api.transaction.entity.FinancialTransaction;
import com.ump.finance.api.transaction.entity.TransactionType;
import com.ump.finance.api.transaction.repository.FinancialTransactionRepository;
import com.ump.finance.api.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MonthlyPaymentService {
    private final MonthlyPaymentRepository monthlyPaymentRepository;
    private final MemberRepository memberRepository;
    private final UserRepository userRepository;
    private final OrganizationRepository organizationRepository;
    private final MonthlyPaymentMapper mapper;
    private final FinancialTransactionRepository financialTransactionRepository;

    @Transactional
    public MonthlyPaymentResponse create(
            UUID currentUserId,
            UUID activeOrganizationId,
            MonthlyPaymentRequest dto) {
        var currentUser = userRepository.findById(currentUserId).
                orElseThrow(
                () -> new NotFoundException("User not found")
                );

        var member = memberRepository.findByIdAndActiveTrueAndOrganizationId(dto.memberId(), activeOrganizationId).
                orElseThrow(()-> new NotFoundException("Member not found"));

        if(monthlyPaymentRepository.existsByMemberIdAndMonthAndYear(dto.memberId(), dto.month(), dto.year())) {
            throw new ConflictException("Monthly payment already exists for the given member, month and year");
        }

        MonthlyPayment payment= mapper.toEntity(dto);
        payment.setRegisteredBy(currentUser);
        payment.setMember(member);

        this.generateTransaction(payment);

        return mapper.toResponse(monthlyPaymentRepository.save(payment));
    }

    @Transactional(readOnly = true)
    public Page<MonthlyPaymentResponse> getAll(
            UUID organizationId,
            PaymentFilter filter,
            Pageable pageable) {
        return this.monthlyPaymentRepository.findByOrganizationIdWithFilters(
                organizationId,
                filter.year(),
                filter.month(),
                pageable
        ).map(mapper::toResponse);
    }

    @Transactional
    public void delete(UUID id, UUID activeOrganizationId) {
        var payment = monthlyPaymentRepository.findById(id).
                orElseThrow(() -> new NotFoundException("Monthly payment not found"));

        if(!payment.getMember().getOrganization().getId().equals(activeOrganizationId)){
            throw new UnauthorizedException("You are not authorized to delete this monthly payment");
        }
        financialTransactionRepository.deleteByMonthlyPaymentId(payment.getId());
        monthlyPaymentRepository.delete(payment);
    }

    @Transactional
    public MonthlyPaymentResponse update(
            UUID id,
            UUID activeOrganizationId,
            UpdateMonthlyPaymentRequest dto) {
        var payment = monthlyPaymentRepository.findById(id).
                orElseThrow(() -> new NotFoundException("Monthly payment not found"));

        if(!payment.getMember().getOrganization().getId().equals(activeOrganizationId)){
            throw new UnauthorizedException("You are not authorized to update this monthly payment");
        }
        if(dto.month()!=null && dto.year() !=null){
            if(!monthlyPaymentRepository.existsByMemberIdAndMonthAndYear(payment.getMember().getId(), dto.month(), dto.year())){
                throw new ConflictException("Monthly payment already exists to this member for the same month and year");
            }
        }

        mapper.updateEntity(payment, dto);
        return mapper.toResponse(monthlyPaymentRepository.save(payment));
    }

    @Transactional(readOnly = true)
    public Page<MonthlyPaymentResponse> getByMemberId(
            UUID memberId,
            UUID activeOrganizationId,
            PaymentFilter filter,
            Pageable pageable) {
        return monthlyPaymentRepository.findByMemberIdWithFilters(
                memberId,
                activeOrganizationId,
                filter.year(),
                filter.month(),
                pageable
        ).map(mapper::toResponse);
    }


    public void generateTransaction(MonthlyPayment payment){
        if(financialTransactionRepository.existsByMonthlyPaymentId(payment.getId()))
            throw new ConflictException("Monthly payment already exists in financial transactions");

        FinancialTransaction transaction = new FinancialTransaction();
        transaction.setType(TransactionType.INCOME);
        transaction.setCategory("Mensalidade");
        transaction.setValue(payment.getValue());
        transaction.setTransactionDate(payment.getPaymentDate());
        transaction.setCreatedBy(payment.getRegisteredBy());
        transaction.setOrganization(payment.getMember().getOrganization());
        transaction.setMonthlyPayment(payment);

        financialTransactionRepository.save(transaction);
    }
}
