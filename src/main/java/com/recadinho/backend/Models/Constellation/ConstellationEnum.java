package com.recadinho.backend.Models.Constellation;

public enum ConstellationEnum {

    HEART("heart", "Constelação Coração", 10, 9.90),
    CUPIDHEART("cupidheart", "Constelação Coração Cupido", 22, 19.90),
    CAT("cat", "Constelação Gato", 35, 29.90),
    TEAMO("teamo", "Constelação Te Amo", 24, 14.90);

    private String name;
    private final String nome;
    private final int quantidadeEstrelas;
    private final double preco;

    ConstellationEnum(String name, String nome, int quantidadeEstrelas, double preco) {
        this.name = name;
        this.nome = nome;
        this.quantidadeEstrelas = quantidadeEstrelas;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }
        
    public int getQuantidadeEstrelas() {
        return quantidadeEstrelas;
    }
        
    public double getPreco() {
        return preco;
    }

    public String getName() {
        return name;
    }    

}
