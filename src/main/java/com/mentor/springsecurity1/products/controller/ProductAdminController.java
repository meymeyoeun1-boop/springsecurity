package com.mentor.springsecurity1.products.controller;

import com.mentor.springsecurity1.Share.PageResponse;
import com.mentor.springsecurity1.products.dto.request.ProductRequest;
import com.mentor.springsecurity1.products.dto.request.ProductUpdateRequest;
import com.mentor.springsecurity1.products.dto.response.ProductResponse;
import com.mentor.springsecurity1.products.dto.response.ProductResponseDetail;
import com.mentor.springsecurity1.products.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Pageable;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/admin/product")
public class ProductAdminController {

    private final ProductService productService;

    @PostMapping("/add")
    public ResponseEntity<ProductResponseDetail> addProduct(@Valid @RequestBody ProductRequest request){
        ProductResponseDetail response = productService.addProduct(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PutMapping("/{sku}")
    @ResponseStatus(HttpStatus.OK)
    public ProductResponseDetail update(@RequestBody @Valid Long id, ProductUpdateRequest request){
        return productService.update(request, id);
    }
    @ResponseStatus(HttpStatus.OK)
    @DeleteMapping("/{sku}")
    void delete(@PathVariable String sku, Long id){
        productService.delete(sku,id);
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponseDetail create(@RequestBody ProductRequest request,String sku,String name){
        return productService.create(request, sku ,name);
    }

    @GetMapping
    public PageResponse<ProductResponseDetail> list(
            @PageableDefault(size = 10) Pageable pageable) {

        PageResponse<ProductResponseDetail> response = productService.list(pageable);
        return response;
    }

}