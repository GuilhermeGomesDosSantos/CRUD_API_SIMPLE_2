package com.example.crud.CRUD.API.Simple2.service;

import com.example.crud.CRUD.API.Simple2.domain.product.DtoProductRegister;
import com.example.crud.CRUD.API.Simple2.domain.product.DtoProductUpdate;
import com.example.crud.CRUD.API.Simple2.domain.product.Product;
import com.example.crud.CRUD.API.Simple2.domain.product.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    ProductRepository productRepository;

    public Product createProduct(DtoProductRegister dtoProduct){
        Product product = new Product();
        product.setNome(dtoProduct.nome());
        product.setValor(dtoProduct.valor());
        product.setQuantidadeEstoque(dtoProduct.quantidadeEstoque());
        product.setDescricao(dtoProduct.descricao());
        return productRepository.save(product);
    }
}
