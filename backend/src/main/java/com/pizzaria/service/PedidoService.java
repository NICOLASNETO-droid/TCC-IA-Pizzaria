package com.pizzaria.service;

import com.pizzaria.dto.*;
import com.pizzaria.entity.*;
import com.pizzaria.repository.PedidoRepository;
import com.pizzaria.repository.ProdutoRepository;
import com.pizzaria.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository pedidoRepository, UsuarioRepository usuarioRepository, ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.usuarioRepository = usuarioRepository;
        this.produtoRepository = produtoRepository;
    }

    public List<PedidoDTO> listarPorUsuario(Long usuarioId) {
        return pedidoRepository.findByUsuarioIdOrderByDataCriacaoDesc(usuarioId)
                .stream().map(this::toDTO).toList();
    }

    @Transactional
    public PedidoDTO criar(CriarPedidoDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.usuarioId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario);
        pedido.setDataCriacao(LocalDateTime.now());
        pedido.setStatus("ABERTO");

        BigDecimal total = BigDecimal.ZERO;

        for (ItemPedidoCriarDTO itemDTO : dto.itens()) {
            Produto produto = produtoRepository.findById(itemDTO.produtoId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            ItemPedido item = new ItemPedido();
            item.setPedido(pedido);
            item.setProduto(produto);
            item.setQuantidade(itemDTO.quantidade());
            item.setSubtotal(produto.getPreco().multiply(BigDecimal.valueOf(itemDTO.quantidade())));

            pedido.getItens().add(item);
            total = total.add(item.getSubtotal());
        }

        pedido.setTotal(total);
        pedido.setStatus("CONFIRMADO");
        return toDTO(pedidoRepository.save(pedido));
    }

    private PedidoDTO toDTO(Pedido pedido) {
        List<ItemPedidoDTO> itens = pedido.getItens().stream()
                .map(item -> new ItemPedidoDTO(
                        item.getProduto().getId(),
                        item.getProduto().getNome(),
                        item.getQuantidade(),
                        item.getProduto().getPreco(),
                        item.getSubtotal()
                ))
                .toList();
        return new PedidoDTO(pedido.getId(), pedido.getDataCriacao(), pedido.getStatus(), pedido.getTotal(), itens);
    }
}

