package com.ordenes.productos.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ordenes.productos.dto.OrderResponseDTO;
import com.ordenes.productos.model.OrderProducts;
import com.ordenes.productos.repository.OrderProductsRepository;
import com.ordenes.productos.services.OrderServicesImpl;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias - OrderServicesImpl")
public class OrderServicesImplTest {

  @Mock
  private OrderProductsRepository orderProductsRepository;

  @InjectMocks
  private OrderServicesImpl OrderServices;

  private OrderProducts reserveEntity;

  @BeforeEach
  void setUp() {
    reserveEntity = new OrderProducts();
    reserveEntity.setId(1L);
    reserveEntity.setNameClient("Catalina Saez");
    reserveEntity.setProducts("Cama para gato");
    reserveEntity.setDateOrder("2026-05-01");
    reserveEntity.setTotal(23990);
  };

  @Test
  @DisplayName("Debería obtener todas las compras")
  void deberiaObtenerTodasLasCompras() {

    OrderProducts usuario2 = new OrderProducts();
    usuario2.setId(2L);
    usuario2.setNameClient("Catalina Saez");
    usuario2.setProducts("Cama para gato");
    usuario2.setDateOrder("2026-05-01");
    usuario2.setTotal(23990);

    when(orderProductsRepository.findAll()).thenReturn(Arrays.asList(reserveEntity, usuario2));
    List<OrderResponseDTO> resultado = OrderServices.getAllOrders();

    assertNotNull(resultado);
    assertEquals(2, resultado.size());
    assertEquals("Catalina Saez", resultado.get(0).getNameClient());
    assertEquals("Catalina Saez", resultado.get(1).getNameClient());
    verify(orderProductsRepository, times(1)).findAll();

  };

  @Test
  @DisplayName("Debería obtener una compra por id")
  void deberiaObtenerUnaCompraPorId() {

    when(orderProductsRepository.findById(1L)).thenReturn(Optional.of(reserveEntity));

    Optional<OrderResponseDTO> resultado = OrderServices.getOrderById(1L);

    assertNotNull(resultado);
    assertEquals(true, resultado.isPresent());
    assertEquals(1L, resultado.get().getId());
    assertEquals("Catalina Saez", resultado.get().getNameClient());
    assertEquals("Cama para gato", resultado.get().getProducts());
    assertEquals(23990, resultado.get().getTotal());

    verify(orderProductsRepository, times(1)).findById(1L);

  };

  @Test
  @DisplayName("Debería guardar una compra")
  void deberiaGuardarUnaCompra() {

    when(orderProductsRepository.save(reserveEntity)).thenReturn(reserveEntity);

    OrderProducts resultado = orderProductsRepository.save(reserveEntity);

    assertNotNull(resultado);
    assertEquals("Catalina Saez", resultado.getNameClient());
    assertEquals("Cama para gato", resultado.getProducts());

    verify(orderProductsRepository, times(1)).save(reserveEntity);
  };

  @Test
  @DisplayName("Debería retornar vacío cuando no existe el id")
  void deberiaRetornarVacioCuandoNoExisteElId() {

    when(orderProductsRepository.findById(99L)).thenReturn(Optional.empty());

    Optional<OrderResponseDTO> resultado = OrderServices.getOrderById(99L);

    assertEquals(false, resultado.isPresent());

    verify(orderProductsRepository, times(1)).findById(99L);
  };
};
