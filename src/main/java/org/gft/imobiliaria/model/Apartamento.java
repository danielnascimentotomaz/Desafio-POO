package org.gft.imobiliaria.model;

public class Apartamento extends Imovel {

    private static final int VALOR_MENSAL = 600;

    public Apartamento() {
    }

    public Apartamento(String endereco, String numero, Proprietario proprietario) {
        super(endereco, numero, proprietario);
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
    public boolean estaAlugado() {
        return alugado;
    }

    @Override
    public Integer calcularAluguel(int meses) {
        return VALOR_MENSAL * meses;
    }
}
