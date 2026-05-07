package com.ordenes.productos.controllers;

import java.util.List;
import java.util.Optional;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ordenes.productos.dto.CreateOrderRequestDTO;
import com.ordenes.productos.dto.OrderResponseDTO;
import com.ordenes.productos.dto.UpdateOrderRequestDTO;
import com.ordenes.productos.services.OrderServices;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/orders-pet")
public class OrdersControllers {
  private final OrderServices service;

  public OrdersControllers(OrderServices service) {
    this.service = service;
  }

  @GetMapping
  public ResponseEntity<List<OrderResponseDTO>> getAll() {
    List<OrderResponseDTO> orders = service.getAllOrders();

    orders.forEach(dto -> addLinks(dto));
    return ResponseEntity.ok(orders);
  }

  @GetMapping("/{id}")
  public ResponseEntity<?> getById(@PathVariable Long id) {
    Optional<OrderResponseDTO> order = service.getOrderById(id);

    if (order.isEmpty()) {
      return ResponseEntity.status(404).body("No se encontro la orden por el id:" + id);
    }
    addLinks(order.get());
    return ResponseEntity.ok(order);
  }

  @PostMapping
  public ResponseEntity<?> createOrder(@Valid @RequestBody CreateOrderRequestDTO request) {
    OrderResponseDTO newOrder = service.createOrder(request);

    addLinks(newOrder);
    return ResponseEntity.ok(newOrder);
  }

  @PutMapping("/{id}")
  public ResponseEntity<?> updateOrder(@PathVariable Long id, @Valid @RequestBody UpdateOrderRequestDTO body) {
    OrderResponseDTO ordenActualizada = service.updateOrder(body, id);

    if (ordenActualizada == null) {
      return ResponseEntity.status(404).body("Order not found");
    }
    addLinks(ordenActualizada);
    return ResponseEntity.ok(ordenActualizada);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<String> deleteOrder(@PathVariable Long id) {
    Boolean isDeleted = service.deleteOrder(id);

    if (!isDeleted) {
      return ResponseEntity.status(404).body("Orden no encontrada por el id " + id);
    }

    return ResponseEntity.status(204).body("Orden eliminada");

  }

  public void addLinks(OrderResponseDTO dto) {
    dto.add(linkTo(methodOn(OrdersControllers.class).getAll()).withRel("orders-products"));
    dto.add(linkTo(methodOn(OrdersControllers.class).getById(dto.getId())).withSelfRel());
    dto.add(linkTo(methodOn(OrdersControllers.class).createOrder(null)).withRel("create"));
    dto.add(linkTo(methodOn(OrdersControllers.class).updateOrder(dto.getId(), null)).withRel("update"));
    dto.add(linkTo(methodOn(OrdersControllers.class).deleteOrder(dto.getId())).withRel("delete"));
  }
};
