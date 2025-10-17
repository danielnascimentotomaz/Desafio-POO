package org.gft.imobiliaria.model;

public class Apartamento extends Imovel {

    private static final int VALOR_MENSAL = 600;

    public Apartamento() {
    }

    public Apartamento(String endereco, String numero, Proprietario proprietario) {
        super(endereco,numero,proprietario,VALOR_MENSAL);
    }

    @Override
    public String toString() {
        return "Tipo do imovel : Apartamento\n" +
                "Proprietario: " + getProprietario().getNome() + "\n" +
                "Contato: " + getProprietario().getTelefone() + "\n" +
                "Endereco: " + getEndereco() + "\n" +
                "Numero: " + getNumero() + "\n" +
                "Alugado: " + isAlugado() + "\n";
    }

    @Override
    public String estaAlugado() {
        if(isAlugado()){
            return "O apartamento de numero " + getNumero() + " esta alugado";
        } else {
            return "O apartamento de numero " + getNumero() + " esta disponível";
        }
    }

    @Override
    public Integer calcularAluguel(int meses) {
        double total = VALOR_MENSAL * meses;
        double desconto = 0;

        if (meses >= 36) {       // 3 anos ou mais
            desconto = 0.15;
        } else if (meses >= 24) { // 2 anos
            desconto = 0.10;
        } else if (meses >= 12) { // 1 ano
            desconto = 0.05;
        }

        total = total * (1 - desconto);
        return (int) Math.round(total);
    }
}
