package org.gft.imobiliaria.model;

public class Casa extends Imovel{
    private static final int VALOR_MENSAL = 800;

    public Casa() {
    }

    public Casa(String endereco, String numero, Proprietario proprietario) {
        super(endereco, numero, proprietario);
    }

    @Override
    public String toString() {
        return "Tipo do imovel: Casa\n" +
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
