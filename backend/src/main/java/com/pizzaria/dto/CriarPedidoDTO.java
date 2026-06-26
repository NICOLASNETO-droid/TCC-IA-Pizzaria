package com.pizzaria.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CriarPedidoDTO(
        @NotNull Long usuarioId,
        @NotEmpty List<ItemPedidoCriarDTO> itens
) {}

