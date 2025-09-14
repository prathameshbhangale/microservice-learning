package com.microservices.product_service.mappers;


import com.microservices.product_service.dto.ProductResponse;
import com.microservices.product_service.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductMapper {
    ProductResponse todto(Product product);
    List<ProductResponse> toDtos(List<Product> products);
}
