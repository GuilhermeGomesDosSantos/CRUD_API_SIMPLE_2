package com.example.crud.CRUD.API.Simple2.controller;

import com.example.crud.CRUD.API.Simple2.domain.product.DtoDetailsProduct;
import com.example.crud.CRUD.API.Simple2.domain.product.DtoProductRegister;
import com.example.crud.CRUD.API.Simple2.domain.product.Product;
import com.example.crud.CRUD.API.Simple2.domain.product.ProductRepository;
import com.example.crud.CRUD.API.Simple2.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping
public class controllerProduct {

    @Autowired
    ProductService productService;

    @Autowired
    ProductRepository repository;

    @PostMapping("/registerProduct")
    public ResponseEntity registerProduct (@RequestBody @Valid DtoProductRegister dtoProduct, UriComponentsBuilder uriComponentsBuilder){
        Product product =  productService.createProduct(dtoProduct);

        var uri = uriComponentsBuilder.path("/products/{id}").buildAndExpand(product.getId()).toUri();
        return ResponseEntity.created(uri).body(new DtoDetailsProduct(product));
    }

    @GetMapping("/products/{id}")
    public ResponseEntity searchProductsId(@PathVariable Long id){
        var product = repository.getReferenceById(id);

        return ResponseEntity.ok(new DtoDetailsProduct(product));
    }

    @GetMapping("/products")
    public List<DtoDetailsProduct> searchAllProducts (@PageableDefault(sort = {"id"}, size = 5)Pageable pageable){
        var users = repository.findAll(pageable);
        var listUser = users.stream().map(DtoDetailsProduct::new).toList();
        return listUser;
    }
}
