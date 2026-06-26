package com.pizzaria.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PedidoDTO(Long id, LocalDateTime dataCriacao, String status, BigDecimal total, List<ItemPedidoDTO> itens) {}

