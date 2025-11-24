package com.estudando;


abstract class Veiculo {
    private String marca;
    private String modelo;
    private String cor;
    private int ano;
    private int km;
    private double tabela;
    private double preco;

    public Veiculo(String marca, String modelo, String cor, int ano, int km, double tabela) {
        
        if (ano < 1886) throw new IllegalArgumentException("Ano inválido!");
        if (km < 0) throw new IllegalArgumentException("Km não pode ser negativa!");
        if (tabela < 0) throw new IllegalArgumentException("Preço não pode ser negativo!");

        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
        this.km = km;
        this.tabela = tabela;
        this.preco = 0;
    }

    

    public abstract void exibirInfo(); // método abstrato

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public String getCor() { return cor; }
    public int getAno() { return ano; }
    public int getKm() { return km; }
    public double getTabela() { return tabela; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }
}

