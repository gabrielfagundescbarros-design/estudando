
package com.estudando;

public record ResumoCarro(String marca, String modelo, double preco) {
    // Podemos adicionar métodos, se necessário
    public String formatar() {
        return String.format("Carro: %s %s | Preço: R$ %.2f", marca, modelo, preco);
    }
}
