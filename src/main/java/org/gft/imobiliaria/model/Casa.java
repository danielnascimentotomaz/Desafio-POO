package org.gft.imobiliaria.model;

public class Casa extends Imovel{
    private static final int VALOR_MENSAL = 800;

    public Casa() {
    }

    public Casa(String endereco, String numero, Proprietario proprietario) {
        super(endereco, numero, proprietario,VALOR_MENSAL);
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
    public String estaAlugado() {
        if (isAlugado()) {
            return "A casa esta alugada";
        } else {
            return "A casa esta disponível";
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
