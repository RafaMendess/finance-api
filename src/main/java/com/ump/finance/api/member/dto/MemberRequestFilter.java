package com.ump.finance.api.member.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Filtros para listagem de membros")
public record MemberRequestFilter(@Schema(description = "Retorna somente membros ativos", example = "true") Boolean activeOnly) {
}
