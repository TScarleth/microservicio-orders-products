package com.ordenes.productos.mapper;

import com.ordenes.productos.dto.OrderResponseDTO;
import com.ordenes.productos.model.OrderProducts;

public class OrderMapper {

  public static OrderProducts toEntity(OrderResponseDTO dto) {
    OrderProducts order = new OrderProducts();
    order.setNameClient(dto.getNameClient());
    order.setProducts(dto.getProducts());
    order.setDateOrder(dto.getDateOrder());
    order.setTotal(dto.getTotal());

    return order;
  };

  public static OrderResponseDTO toDTO(OrderProducts entity) {
    OrderResponseDTO dto = new OrderResponseDTO();
    dto.setId(entity.getId());
    dto.setNameClient(entity.getNameClient());
    dto.setProducts(entity.getProducts());
    dto.setDateOrder(entity.getDateOrder());
    dto.setTotal(entity.getTotal());

    return dto;
  };
}