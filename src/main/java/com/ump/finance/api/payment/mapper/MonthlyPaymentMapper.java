package com.ump.finance.api.payment.mapper;

import com.ump.finance.api.payment.dto.MonthlyPaymentRequest;
import com.ump.finance.api.payment.dto.MonthlyPaymentResponse;
import com.ump.finance.api.payment.dto.UpdateMonthlyPaymentRequest;
import com.ump.finance.api.payment.entity.MonthlyPayment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MonthlyPaymentMapper {
    @Mapping(target = "memberId", source = "member.id")
    @Mapping(target = "memberName", source = "member.name")
    @Mapping(target = "registeredById", source = "registeredBy.id")
    MonthlyPaymentResponse toResponse(MonthlyPayment monthlyPayment);

    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "registeredBy", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target="member", ignore = true)
    MonthlyPayment toEntity(MonthlyPaymentRequest dto);

    @Mapping(target ="createdAt", ignore = true)
    @Mapping(target = "registeredBy", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "member", ignore = true)
    void updateEntity(@MappingTarget MonthlyPayment monthlyPayment, UpdateMonthlyPaymentRequest dto);
}
