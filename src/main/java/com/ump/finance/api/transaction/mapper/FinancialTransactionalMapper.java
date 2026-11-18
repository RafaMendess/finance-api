package com.ump.finance.api.transaction.mapper;

import com.ump.finance.api.transaction.dto.FinancialTransactionRequest;
import com.ump.finance.api.transaction.dto.FinancialTransactionResponse;
import com.ump.finance.api.transaction.dto.UpdateFinancialTransactionRequest;
import com.ump.finance.api.transaction.entity.FinancialTransaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface FinancialTransactionalMapper {

    @Mapping(target = "monthlyPaymentId", source = "monthlyPayment.id")
    @Mapping(target = "createdBy",source = "createdBy.id")
    FinancialTransactionResponse toResponse(FinancialTransaction financialTransaction);

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "createdBy",ignore = true)
    @Mapping(target = "monthlyPayment",ignore = true)
    @Mapping(target= "organization", ignore = true)
    FinancialTransaction toEntity(FinancialTransactionRequest financialTransactionRequest);

    @Mapping(target = "id",ignore = true)
    @Mapping(target = "createdBy",ignore = true)
    @Mapping(target = "monthlyPayment",ignore = true)
    @Mapping(target = "organization",ignore = true)

    void updateEntity(UpdateFinancialTransactionRequest dto, @MappingTarget FinancialTransaction financialTransaction);
}
