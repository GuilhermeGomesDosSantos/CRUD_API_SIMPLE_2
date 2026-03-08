package com.example.crud.CRUD.API.Simple2.domain.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record DtoProductRegister(

        @NotBlank
        String nome,
        @NotNull
        BigDecimal valor,
        @NotNull
        Integer quantidadeEstoque,
        @NotBlank
        String descricao) {
}
