package com.example.crud.CRUD.API.Simple2.domain.product;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.Objects;

@Table(name = "products")
@Entity(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private BigDecimal valor;
    private Integer quantidadeEstoque;
    private String descricao;

    //public Public(){}
    public Product(){
    }
    public void updateProduct(DtoProductUpdate dtoProductUpdate){
        if(dtoProductUpdate.valor() != null) this.valor = dtoProductUpdate.valor();
        if(dtoProductUpdate.nome() != null) this.nome = dtoProductUpdate.nome();
        if(dtoProductUpdate.quantidadeEstoque() != null) this.quantidadeEstoque = dtoProductUpdate.quantidadeEstoque();
        if(dtoProductUpdate.descricao() != null) this.descricao = dtoProductUpdate.descricao();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Integer getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(Integer quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
