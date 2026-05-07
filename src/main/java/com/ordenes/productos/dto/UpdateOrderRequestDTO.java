package com.ordenes.productos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateOrderRequestDTO {

  @NotBlank(message = "Debe contener al menos un producto")
  private String products;

  @NotNull(message = "El monto es obligatorio")
  private int total;

}
