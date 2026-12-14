package com.example.produtos_api;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    // Armazenamento em memória
    private static final List<Produto> produtos = new ArrayList<>();
    private static int proximoId = 1;

    // GET /produtos -> lista todos
    @GetMapping
    public List<Produto> listar() {
        return produtos;
    }

    // GET /produtos/{id} -> busca um produto
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Integer id) {
        for (Produto p : produtos) {
            if (p.getId().equals(id)) {
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // POST /produtos -> adiciona um produto
    @PostMapping
    public ResponseEntity<Produto> adicionar(@RequestBody Produto produto) {
        produto.setId(proximoId++);
        produtos.add(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(produto);
    }

    // PATCH /produtos/{id} -> atualiza os campos enviados
    @PatchMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Integer id, @RequestBody Produto dados) {
        for (Produto p : produtos) {
            if (p.getId().equals(id)) {
                if (dados.getNome() != null) {
                    p.setNome(dados.getNome());
                }
                if (dados.getPreco() != null) {
                    p.setPreco(dados.getPreco());
                }
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /produtos/{id} -> remove um produto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Integer id) {
        boolean removido = produtos.removeIf(p -> p.getId().equals(id));
        if (removido) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}