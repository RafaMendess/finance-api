package com.ump.finance.api.transaction.service;

import com.ump.finance.api.common.exceptions.NotFoundException;
import com.ump.finance.api.organization.repository.OrganizationRepository;
import com.ump.finance.api.payment.repository.MonthlyPaymentRepository;
import com.ump.finance.api.transaction.dto.UpdateFinancialTransactionRequest;
import com.ump.finance.api.transaction.mapper.FinancialTransactionalMapper;
import com.ump.finance.api.transaction.dto.FinancialTransactionRequest;
import com.ump.finance.api.transaction.dto.FinancialTransactionResponse;
import com.ump.finance.api.transaction.dto.TransactionFilter;
import com.ump.finance.api.transaction.entity.FinancialTransaction;
import com.ump.finance.api.transaction.repository.FinancialTransactionRepository;
import com.ump.finance.api.user.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FinancialTransactionService {
    private final FinancialTransactionRepository repository;
    private final OrganizationRepository organizationRepository;
    private final UserRepository userRepository;
    private final MonthlyPaymentRepository monthlyPaymentRepository;
    private final FinancialTransactionalMapper mapper;


    @Transactional
    public FinancialTransactionResponse create(
            UUID activeOrganizationId,
            UUID currentUserId,
            FinancialTransactionRequest dto) {
        var currentUser = userRepository.findById(currentUserId).
                orElseThrow(()-> new NotFoundException("User not found"));
        var organization = organizationRepository.findById(activeOrganizationId).
                orElseThrow(()-> new NotFoundException("Organization not found"));

        FinancialTransaction transaction;
        if(dto.monthlyPaymentId() ==null){
            transaction = mapper.toEntity(dto);
            transaction.setOrganization(organization);
            transaction.setCreatedBy(currentUser);

            return mapper.toResponse(repository.save(transaction));
        }

        var payment = monthlyPaymentRepository.findByIdAndOrganization(dto.monthlyPaymentId(),activeOrganizationId).
                orElseThrow(()-> new NotFoundException("Monthly payment not found"));

        transaction=mapper.toEntity(dto);
        transaction.setOrganization(organization);
        transaction.setCreatedBy(currentUser);
        transaction.setMonthlyPayment(payment);

        return mapper.toResponse(repository.save(transaction));
    }

    @Transactional(readOnly = true)
    public Page<FinancialTransactionResponse> getAll(
            UUID activeOrganizationId,
            TransactionFilter filter,
            Pageable pageable
    ) {
        return this.repository.findByOrganizationWithFilters(
                activeOrganizationId,
                filter.type(),
                filter.category(),
                filter.startDate(),
                filter.endData(),
                filter.isMonthlyPayment(),
                pageable).map(mapper::toResponse);
    }

    @Transactional
    public FinancialTransactionResponse update(
            UUID activeOrganizationId,
            UUID id,
            UpdateFinancialTransactionRequest dto) {
        var transaction = repository.findByIdAndOrganizationId(id,activeOrganizationId).
                orElseThrow(()-> new NotFoundException("Financial transaction not found"));

        mapper.updateEntity(dto,transaction);
        return mapper.toResponse(repository.save(transaction));
    }

    public void delete(UUID activeOrganizationId, UUID id) {
        var transaction = repository.findByIdAndOrganizationId(id,activeOrganizationId).
                orElseThrow(()-> new NotFoundException("Financial transaction not found"));

        repository.delete(transaction);
    }

    public FinancialTransactionResponse getById(UUID activeOrganizationId, UUID id) {
        return mapper.toResponse(repository.findByIdAndOrganizationId(id,activeOrganizationId).
                orElseThrow(()-> new NotFoundException("Financial transaction not found")));
    }
}
