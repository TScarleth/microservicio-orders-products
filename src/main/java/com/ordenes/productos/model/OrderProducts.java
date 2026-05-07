package com.ordenes.productos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "orderProducts")
public class OrderProducts {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "NAME CLIENT")
  private String nameClient;

  @Column(name = "PRODUCTS")
  private String products;

  @Column(name = "DATE ORDER")
  private String dateOrder;

  @Column(name = "TOTAL")
  private int total;
}
