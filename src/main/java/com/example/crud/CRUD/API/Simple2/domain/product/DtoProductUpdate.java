package com.example.crud.CRUD.API.Simple2.domain.product;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record DtoProductUpdate(
        @NotNull
        Long id,
        String nome,
        BigDecimal valor,
        Integer quantidadeEstoque,
        String descricao
) {
}
