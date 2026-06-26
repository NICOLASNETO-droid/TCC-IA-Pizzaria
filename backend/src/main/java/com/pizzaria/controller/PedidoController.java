package com.pizzaria.controller;

import com.pizzaria.dto.CriarPedidoDTO;
import com.pizzaria.dto.PedidoDTO;
import com.pizzaria.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "http://localhost:5173")
public class PedidoController {
    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public List<PedidoDTO> listar(@RequestParam Long usuarioId) {
        return pedidoService.listarPorUsuario(usuarioId);
    }

    @PostMapping
    public PedidoDTO criar(@Valid @RequestBody CriarPedidoDTO dto) {
        return pedidoService.criar(dto);
    }
}

