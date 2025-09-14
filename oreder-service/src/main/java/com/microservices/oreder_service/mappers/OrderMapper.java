package com.microservices.oreder_service.mappers;

import com.microservices.oreder_service.dto.OrderRequest;
import com.microservices.oreder_service.dto.OrderResponse;
import com.microservices.oreder_service.model.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface OrderMapper {

    @Mapping(target = "price" ,expression = "java(order.getPrice().doubleValue())")
//    @Mapping(target = "orderStatus", expression = "java(order.getOrderStatus() != null ? order.getOrderStatus().toString() : null)")
    @Mapping(target = "orderId", expression = "java(order.getId().toString())")
    OrderResponse toDto(Order order);

    @Mapping(target = "price", expression = "java(new java.math.BigDecimal(orderRequest.getPrice()))")
    Order toEntity(OrderRequest orderRequest);
}
