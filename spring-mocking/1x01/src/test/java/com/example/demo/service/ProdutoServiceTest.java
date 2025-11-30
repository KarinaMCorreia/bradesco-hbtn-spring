package com.example.demo.service;

import com.example.demo.model.Produto;
import com.example.demo.repository.ProdutoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ProdutoServiceTest {

    @Mock
    private ProdutoRepository produtoRepository;

    @InjectMocks
    private ProdutoService produtoService;

    @Test
    void deveRetornarProdutoQuandoIdExistir() {
        // arrange
        Long id = 1L;
        Produto produto = new Produto(id, "Produto Teste", 99.9);

        Mockito.when(produtoRepository.findById(id))
                .thenReturn(Optional.of(produto));

        // act
        Produto resultado = produtoService.buscarPorId(id);

        // assert
        assertNotNull(resultado);
        assertEquals(id, resultado.getId());
        assertEquals("Produto Teste", resultado.getNome());
        assertEquals(99.9, resultado.getPreco());

        Mockito.verify(produtoRepository).findById(id);
    }

    @Test
    void deveLancarExcecaoQuandoProdutoNaoExistir() {
        // arrange
        Long id = 2L;

        Mockito.when(produtoRepository.findById(id))
                .thenReturn(Optional.empty());

        // act + assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> produtoService.buscarPorId(id)
        );

        assertEquals("Produto não encontrado", exception.getMessage());
        Mockito.verify(produtoRepository).findById(id);
    }
}