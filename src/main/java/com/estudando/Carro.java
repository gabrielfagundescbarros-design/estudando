package com.estudando;


public class Carro extends Veiculo implements Vendavel {
    private Carrocerias carroceria;

    public Carro(String marca, String modelo, Carrocerias carroceria, String cor, int ano, int km, double tabela) {
        super(marca, modelo, cor, ano, km, tabela); // preço começa 0
        this.carroceria = carroceria;
    }

    @Override
    public double calcularPreco() {
        // Exemplo: preço baseado na tabela FIPE e quilometragem
        double descontoKm = (getKm() > 50000) ? 0.90 : 0.95; // mais km, mais desconto
        double precoFinal = getTabela() * descontoKm;
        // Atualiza o preço do veículo
        setPreco(precoFinal);
        return precoFinal;
    }



    public Carrocerias getCarroceria() {
        return carroceria;
    }
   
    @Override
    public void exibirInfo() {

        System.out.println("-------------- Carro Cadastrado --------------");
        System.out.printf("%-20s %-20s\n", "Marca: " + getMarca(), "Modelo: " + getModelo());
        System.out.printf("%-20s %-20s\n", "Carroceria: " + getCarroceria(), "Cor: " + getCor());
        System.out.printf("%-20s %-20s\n", "Ano: " + getAno(), "Km: " + getKm());
        System.out.printf("%-20s %-20s\n", String.format("Tabela: R$ %.2f", getTabela()), String.format("Preço: R$ %.2f", getPreco()));
        System.out.println("---------------------------------------------");
    }
    
}
