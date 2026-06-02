package com.bn.demo.models;

import jakarta.persistence.*;

import java.math.BigDecimal;

// Mapeia a classe como uma entidade JPA vinculada a uma tabela no banco de dados
@Entity
// Define o nome da tabela correspondente no banco de dados
@Table(name = "TB_PRODUTO")
public class ProdutoModel {

    // Marca o campo como chave primária da entidade
    @Id
    // Define que o valor da chave primária é gerado automaticamente pelo banco de dados
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    // Mapeia o campo para a coluna com o nome especificado na tabela
    @Column(name = "preco_do_produto")
    private BigDecimal preco;
    // Mapeia o campo para a coluna com o nome especificado na tabela
    @Column(name = "quant_estoque")
    private Integer estoque;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getPreco() { return preco; }

    public void setPreco(BigDecimal preco) { this.preco = preco; }

    public String getNome() { return nome; }

    public void setNome(String nome) { this.nome = nome; }

    public Integer getEstoque() { return estoque; }

    public void setEstoque(Integer estoque) { this.estoque = estoque; }
}
