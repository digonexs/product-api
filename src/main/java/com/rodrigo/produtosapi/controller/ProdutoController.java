package com.rodrigo.produtosapi.controller;

import com.rodrigo.produtosapi.model.Produto;
import com.rodrigo.produtosapi.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping ("produtos")
public class ProdutoController {

    private ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public Produto salvar(@RequestBody Produto produto) {
       System.out.println("Salvar produto: " + produto);

       var id = UUID.randomUUID().toString();
       produto.setId(id);

       produtoRepository.save(produto);
       return produto;
    }

    @GetMapping("/{id}")
    public Produto obterPorId(@PathVariable("id") String id) {
        System.out.println("Obter produtor pelo ID: " + id);

        return produtoRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deletarPorId(@PathVariable("id") String id) {
        System.out.println("Deletar produto pelo ID: " + id);

        produtoRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public void atualizarPorId(@PathVariable("id") String id,
                               @RequestBody Produto produto) {
        System.out.println("Atualizar produto por ID: " + id);

        produto.setId(id);
        produtoRepository.save(produto);
    }

    @GetMapping
    public List<Produto> buscarPorNome(@RequestParam("nome") String nome) {
        System.out.println("Buscar produto por nome: " + nome);

        return produtoRepository.findByNome(nome);
    }
}