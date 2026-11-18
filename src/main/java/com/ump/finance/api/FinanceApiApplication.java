package com.ump.finance.api;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
		info = @Info(
				title = "Finance API",
				version = "v1",
				description = "API para gerenciamento financeiro multi-organização. Use o token JWT retornado pelo login no botão Authorize."),
		tags = {
				@Tag(name = "Autenticação", description = "Cadastro, login e gerenciamento de tokens"),
				@Tag(name = "Organizações", description = "Organizações do usuário autenticado"),
				@Tag(name = "Membros", description = "Membros da organização ativa"),
				@Tag(name = "Memberships", description = "Convites e papéis dos membros"),
				@Tag(name = "Pagamentos mensais", description = "Pagamentos mensais dos membros"),
				@Tag(name = "Transações financeiras", description = "Lançamentos financeiros"),
				@Tag(name = "Dashboard", description = "Indicadores e resumos financeiros"),
				@Tag(name = "Configurações", description = "Configurações anuais da organização")
		}
)
@SecurityScheme(
		name = "bearerAuth",
		type = SecuritySchemeType.HTTP,
		scheme = "bearer",
		bearerFormat = "JWT",
		description = "Autenticação via JWT Bearer token"
)
public class FinanceApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinanceApiApplication.class, args);
	}

}
