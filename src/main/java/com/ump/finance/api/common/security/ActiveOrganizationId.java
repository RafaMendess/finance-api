package com.ump.finance.api.common.security;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
@Parameter(
	name = "X-Organization-Id",
	in = ParameterIn.HEADER,
	description = "Identificador da organização ativa",
	required = true,
	example = "00000000-0000-0000-0000-000000000001"
)
public @interface ActiveOrganizationId {
}
