package com.mentor.springsecurity1.products.service;

import com.mentor.springsecurity1.Share.PageResponse;
import com.mentor.springsecurity1.products.dto.request.ProductRequest;
import com.mentor.springsecurity1.products.dto.request.ProductUpdateRequest;
import com.mentor.springsecurity1.products.dto.response.ProductResponseDetail;
import com.mentor.springsecurity1.products.entity.ProductStatus;

import org.springframework.data.domain.Pageable;



public interface ProductService {

 ProductResponseDetail create(ProductRequest request, String sku, String name, String description);

 PageResponse<ProductResponseDetail> list(Pageable pageable);

    ProductResponseDetail addProduct(ProductRequest request);

    ProductResponseDetail update(Long id,ProductRequest request);

    void delete(String sku, Long id);

    ProductResponseDetail getById(Long id);

    ProductResponseDetail create(ProductRequest request,String sku,String name);

    ProductResponseDetail update(ProductUpdateRequest request,Long id);

    void active(String sku);

    void inactive(String sku);

    ProductResponseDetail getProductId(Long id );

    ProductResponseDetail activateProduct(Long id);

    PageResponse<ProductRequest> listUserSide(ProductStatus status, Pageable pageable);

    ProductRequest getId(ProductStatus status, Long id);



}
