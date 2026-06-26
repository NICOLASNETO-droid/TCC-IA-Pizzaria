package com.pizzaria.service;

import com.pizzaria.dto.ProdutoDTO;
import com.pizzaria.entity.Produto;
import com.pizzaria.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<ProdutoDTO> listarAtivos() {
        return produtoRepository.findByAtivoTrue().stream()
                .map(this::toDTO)
                .toList();
    }

    private ProdutoDTO toDTO(Produto produto) {
        return new ProdutoDTO(produto.getId(), produto.getNome(), produto.getPreco(), produto.getDescricao(), produto.getAtivo());
    }
}

