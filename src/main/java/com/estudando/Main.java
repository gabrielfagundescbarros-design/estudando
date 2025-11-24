package com.estudando;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        ArrayList<Veiculo> listaCarros = new ArrayList<>();
        ArrayList<ResumoCarro> resumos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Quantos carros deseja cadastrar?");
        int quantidade = scanner.nextInt();
        scanner.nextLine(); // Consumir a quebra de linha após o próximoInt()

        for (int i = 0; i < quantidade; i++) {

            System.out.println("\nDigite a marca do carro:");
            String marca = scanner.nextLine();

            System.out.println("Digite o modelo do carro:");
            String modelo = scanner.nextLine();

            System.out.println("Digite a carroceria do carro (SEDAN, HATCH, SUV, CAMINHONETE):");
            String carroceriaInput = scanner.nextLine();
            Carrocerias carroceria = Carrocerias.valueOf(carroceriaInput.toUpperCase());

            System.out.println("Digite a cor do carro:");
            String cor = scanner.nextLine();

            System.out.println("Digite o ano do carro:");
            int ano = scanner.nextInt();
            scanner.nextLine(); // Consumir a quebra de linha após o próximoInt()

            System.out.println("Digite a quilometragem do carro:");
            int km = scanner.nextInt();
            scanner.nextLine(); // Consumir a quebra de linha após o próximoInt()

            System.out.println("Digite o valor da tabela do carro:");
            double tabela = scanner.nextDouble();
            scanner.nextLine(); // Consumir a quebra de linha após o próximoDouble()

            
            Carro novoCarro = new Carro(marca, modelo, carroceria, cor, ano, km, tabela);
            novoCarro.calcularPreco();
            listaCarros.add(novoCarro);
        }
        
        for (Veiculo c : listaCarros) {     
            c.exibirInfo();
            if (c instanceof Carro carro) {
                resumos.add(new ResumoCarro(carro.getMarca(), carro.getModelo(), carro.getPreco()));
            }
        }
        
        System.out.println("\nResumos dos carros cadastrados:");
        for (ResumoCarro resumo : resumos) {
            System.out.println(resumo.formatar());
        }
    }
}