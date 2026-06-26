package com.pizzaria.dto;

import java.math.BigDecimal;

public record ItemPedidoDTO(Long produtoId, String nomeProduto, Integer quantidade, BigDecimal preco, BigDecimal subtotal) {}

