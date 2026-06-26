package com.pizzaria.dto;

import java.math.BigDecimal;

public record ProdutoDTO(Long id, String nome, BigDecimal preco, String descricao, Boolean ativo) {}

