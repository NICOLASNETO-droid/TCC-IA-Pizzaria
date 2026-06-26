package com.pizzaria.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ItemPedidoCriarDTO(
        @NotNull Long produtoId,
        @NotNull @Min(1) Integer quantidade
) {}

