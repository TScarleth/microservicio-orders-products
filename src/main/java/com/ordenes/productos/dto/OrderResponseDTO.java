package com.ordenes.productos.dto;

import org.springframework.hateoas.RepresentationModel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = true)
public class OrderResponseDTO extends RepresentationModel<OrderResponseDTO> {
  private Long id;
  private String nameClient;
  private String products;
  private String dateOrder;
  private int total;
};
