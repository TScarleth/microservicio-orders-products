package com.ordenes.productos.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ordenes.productos.dto.CreateOrderRequestDTO;
import com.ordenes.productos.dto.OrderResponseDTO;
import com.ordenes.productos.dto.UpdateOrderRequestDTO;

@Service
public interface OrderServices {

  public List<OrderResponseDTO> getAllOrders();

  public Optional<OrderResponseDTO> getOrderById(Long id);

  public OrderResponseDTO createOrder(CreateOrderRequestDTO request);

  public OrderResponseDTO updateOrder(UpdateOrderRequestDTO request, Long id);

  public Boolean deleteOrder(Long id);
}
