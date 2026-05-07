package com.ordenes.productos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateOrderRequestDTO {

  @NotBlank(message = "El nombre es obligatorio")
  private String nameClient;

  @NotBlank(message = "Debe contener al menos un producto")
  private String products;

  @NotBlank(message = "La fecha es obligatoria")
  @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "La fecha debe tener formato yyyy-MM-dd")
  private String dateOrder;

  @NotNull(message = "El monto es obligatorio")
  private int total;
};
