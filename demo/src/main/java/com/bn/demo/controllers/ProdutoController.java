package com.bn.demo.controllers;

import com.bn.demo.models.ProdutoModel;
import com.bn.demo.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

// Combina @Controller e @ResponseBody, fazendo os métodos retornarem dados diretamente no corpo da resposta HTTP
@RestController
// Define o caminho base das rotas mapeadas neste controlador
@RequestMapping(path = {"/produtos", "/produtos/"})
public class ProdutoController {

    // Injeta automaticamente a dependência via injeção de dependência do Spring
    @Autowired
    private ProdutoService produtoService;

    // Mapeia requisições HTTP GET para o método
    @GetMapping
        public ResponseEntity<List<ProdutoModel> > buscarTodosOsProdutos(){
          List<ProdutoModel> requeste = produtoService.buscarTodosProdutos();
        return ResponseEntity.ok().body(requeste);
    }

    // Mapeia requisições HTTP POST para o método
    @PostMapping
    // Converte o corpo da requisição JSON para o objeto Java correspondente
    public ResponseEntity <ProdutoModel> criarProdutos(@RequestBody ProdutoModel produtoModel){
        ProdutoModel requeste = produtoService.criarProduto(produtoModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{id}").buildAndExpand(produtoModel.getId())
                .toUri();
        return  ResponseEntity.created(uri).body(requeste);
    }

    // Mapeia requisições HTTP DELETE com parâmetro de caminho para o método
    @DeleteMapping("/{id}")
    // Extrai o valor da variável presente na URL e o passa como argumento para o método
    public ResponseEntity<?> deletarProdutos(@PathVariable Long id){
        produtoService.deletarProduto(id);
        return ResponseEntity.noContent().build();
    }

    // Mapeia requisições HTTP GET com parâmetro de caminho para o método
    @GetMapping("/{id}")
    // Extrai o valor da variável presente na URL e o passa como argumento para o método
    public Optional<ProdutoModel> buscarProdutoPorId(@PathVariable Long id){
        return  produtoService.buscarProdutoId(id);
    }

    // Mapeia requisições HTTP PUT com parâmetro de caminho para o método
    @PutMapping("/{id}")
    // Extrai o valor da variável presente na URL e o passa como argumento para o método | Converte o corpo da requisição JSON para o objeto Java correspondente
    public ResponseEntity <ProdutoModel> atualizarProdutos(@PathVariable Long id, @RequestBody ProdutoModel ProdutoModel){
        ProdutoModel requeste = produtoService.atualizarProduto(id, ProdutoModel);
        return  ResponseEntity.ok().body(requeste);

    }








}
