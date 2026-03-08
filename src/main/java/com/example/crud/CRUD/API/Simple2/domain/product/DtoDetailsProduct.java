package com.example.crud.CRUD.API.Simple2.domain.product;

import java.math.BigDecimal;

public record DtoDetailsProduct(Long id, String nome, BigDecimal valor, Integer quantidadeEstoque, String descricao) {
    public DtoDetailsProduct(Product product){
        this(product.getId(), product.getNome(), product.getValor(), product.getQuantidadeEstoque(), product.getDescricao());
    }
}
