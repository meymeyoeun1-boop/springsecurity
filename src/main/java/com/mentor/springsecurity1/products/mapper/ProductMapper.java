package com.mentor.springsecurity1.products.mapper;

import com.mentor.springsecurity1.category.entity.Category;
import com.mentor.springsecurity1.products.dto.request.ProductRequest;
import com.mentor.springsecurity1.products.dto.response.ProductResponseDetail;
import com.mentor.springsecurity1.products.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "categoryId",source = "category.id")
    @Mapping(target = "categoryName",source = "category.name")
    @Mapping(target = "sku",  source = "sku")
    ProductResponseDetail toProductResponseDetail(Product product);

    @Mapping(target = "category", source = "categoryId")
    @Mapping(target = "sku", source = "sku")
    Product toEntity(ProductRequest request);

    ProductResponseDetail toProductResponseList(Product product);

    ProductRequest toResponse(Product product );


    default Category map(Long categoryId) {
        if (categoryId == null) {
            return null;
        }
        Category category = new Category();
        category.setId(categoryId);
        return category;
    }

}
