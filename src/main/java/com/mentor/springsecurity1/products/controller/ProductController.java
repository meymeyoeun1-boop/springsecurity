package com.mentor.springsecurity1.products.controller;

import com.mentor.springsecurity1.Share.PageResponse;
import com.mentor.springsecurity1.products.dto.response.ProductResponseDetail;
import com.mentor.springsecurity1.products.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Pageable;


@RequestMapping("api/v1/user/products")
@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductResponseDetail getById(@PathVariable Long id){
        return productService.getById(id);
    }

    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/{sku}/active")
    void active(@PathVariable String sku){
        productService.active(sku);
    }

    @ResponseStatus(HttpStatus.OK)
    @PatchMapping("/{sku}/inactive")
    void inactive(@PathVariable String sku){
        productService.inactive(sku);
    }

    @GetMapping
    public PageResponse<ProductResponseDetail> list(
            @PageableDefault(size = 10) Pageable pageable
    ){
        PageResponse<ProductResponseDetail> response = productService.list((org.springframework.data.domain.Pageable) pageable);
        return response;
    }

}
