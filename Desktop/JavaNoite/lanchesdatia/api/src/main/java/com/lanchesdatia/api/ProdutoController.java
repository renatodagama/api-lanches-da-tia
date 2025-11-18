package com.lanchesdatia.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private List<Produto> menuDb = new ArrayList<>();

    public ProdutoController(){
        menuDb.add(new Produto(1L, "Hambúrguer Simples", "Pão, carne, alface", 18.00, "Lanches", true, 15));
        menuDb.add(new Produto(2L, "Refrigerante Lata", "Coca, Guaraná", 8.00, "Bebidas", true, 2));
        menuDb.add(new Produto(3L, "Batata Frita", "Porção crocante", 15.00, "Acompanhametos", true, 10));
        menuDb.add(new Produto(4L, "Brownie", "Chocolate macio", 14.00, "Sobremesas", true, 5));
    }


    private int calcularTempoPreparo(String categoria) {
        if (categoria == null) 
            return 10;
        switch (categoria.toLowerCase()) {
            case "lanches": 
                return 15;
            case "bebidas": 
                return 5;
            case "acompanhamentos": 
                return 10;
            case "sobremesas": 
                return 5;
            default: 
                return 10;
        }
    }

    @GetMapping
    public ResponseEntity<List<Produto>> listarProdutos() {
        List<Produto> disponiveis = menuDb.stream()
                .filter(Produto::getDisponivel)
                .collect(Collectors.toList());
        return ResponseEntity.ok(disponiveis);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarProduto(@PathVariable Long id) {
        Optional<Produto> produto = menuDb.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
        return produto.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Produto>> buscarPorCategoria(@PathVariable String categoria) {
        List<Produto> filtrados = menuDb.stream()
                .filter(p -> p.getCategoria().equalsIgnoreCase(categoria) && p.getDisponivel())
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtrados);
    }

    @PostMapping
    public ResponseEntity<?> adicionarProduto(@RequestBody Produto novoProduto) {
        if (novoProduto.getPreco() <= 0) return ResponseEntity.badRequest().body("O preço deve ser maior que zero.");
        boolean nomeExiste = menuDb.stream().anyMatch(p -> p.getNome().equalsIgnoreCase(novoProduto.getNome()));
        if (nomeExiste) return ResponseEntity.badRequest().body("Já existe um produto com este nome.");

        novoProduto.setId((long) (menuDb.size() + 1));
        novoProduto.setDisponivel(true);
        if (novoProduto.getTempoPreparo() == null || novoProduto.getTempoPreparo() == 0) {
            novoProduto.setTempoPreparo(calcularTempoPreparo(novoProduto.getCategoria()));
        }

        menuDb.add(novoProduto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoProduto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarProduto(@PathVariable Long id, @RequestBody Produto dadosAtualizados) {
        Optional<Produto> produtoOpt = menuDb.stream().filter(p -> p.getId().equals(id)).findFirst();
        if (produtoOpt.isEmpty()) return ResponseEntity.notFound().build();

        Produto produto = produtoOpt.get();
        if (dadosAtualizados.getPreco() != null) {
            if (dadosAtualizados.getPreco() <= 0) return ResponseEntity.badRequest().body("Preço inválido.");
            produto.setPreco(dadosAtualizados.getPreco());
        }
        if (dadosAtualizados.getNome() != null) produto.setNome(dadosAtualizados.getNome());
        if (dadosAtualizados.getDescricao() != null) produto.setDescricao(dadosAtualizados.getDescricao());
        if (dadosAtualizados.getDisponivel() != null) produto.setDisponivel(dadosAtualizados.getDisponivel());

        return ResponseEntity.ok(produto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id) {
        boolean removido = menuDb.removeIf(p -> p.getId().equals(id));
        return removido ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }





}
