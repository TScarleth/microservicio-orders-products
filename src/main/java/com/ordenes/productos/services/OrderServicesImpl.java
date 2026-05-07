package com.ordenes.productos.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ordenes.productos.dto.CreateOrderRequestDTO;
import com.ordenes.productos.dto.OrderResponseDTO;
import com.ordenes.productos.dto.UpdateOrderRequestDTO;
import com.ordenes.productos.mapper.OrderMapper;
import com.ordenes.productos.model.OrderProducts;
import com.ordenes.productos.repository.OrderProductsRepository;

@Service
public class OrderServicesImpl implements OrderServices {

  @Autowired
  private OrderProductsRepository orderProductsRepository;

  public List<OrderResponseDTO> getAllOrders() {
    List<OrderResponseDTO> ordenes = orderProductsRepository.findAll()
        .stream()
        .map(OrderMapper::toDTO)
        .toList();
    return ordenes;
  };

  public Optional<OrderResponseDTO> getOrderById(Long id) {
    Optional<OrderProducts> orderProducts = orderProductsRepository.findById(id);
    Optional<OrderResponseDTO> OrderProductsDTO = orderProducts.map(OrderMapper::toDTO);

    return OrderProductsDTO;
  };

  public OrderResponseDTO createOrder(CreateOrderRequestDTO request) {
    OrderProducts order = new OrderProducts();
    order.setNameClient(request.getNameClient());
    order.setProducts(request.getProducts());
    order.setDateOrder(request.getDateOrder());
    order.setTotal(request.getTotal());
    orderProductsRepository.save(order);

    OrderResponseDTO newOrder = OrderMapper.toDTO(order);
    return newOrder;
  };

  public OrderResponseDTO updateOrder(UpdateOrderRequestDTO request, Long id) {
    Optional<OrderProducts> orderOptional = orderProductsRepository.findById(id);

    if (orderOptional.isEmpty()) {
      return null;
    }
    OrderProducts order = orderOptional.get();
    order.setProducts(request.getProducts());
    order.setTotal(request.getTotal());
    orderProductsRepository.save(order);

    OrderResponseDTO updateOrder = OrderMapper.toDTO(order);
    return updateOrder;
  };

  public Boolean deleteOrder(Long id) {
    Boolean existOrder = orderProductsRepository.existsById(id);
    if (existOrder) {
      orderProductsRepository.deleteById(id);
      return true;
    }

    return false;
  };
}