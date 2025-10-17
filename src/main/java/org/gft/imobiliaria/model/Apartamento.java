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
        String info = "Tipo do imovel: Apartamento\n" +
                "Proprietário: " + getProprietario().getNome() + "\n" +
                "Contato do proprietário: " + getProprietario().getTelefone() + "\n" +
                "Endereço: " + getEndereco() + "\n" +
                "Número: " + getNumero() + "\n" +
                "Alugado: " + (isAlugado() ? "Sim" : "Não") + "\n";

        if (isAlugado() && getInquilino() != null) {
            info += "----- Dados do Inquilino -----\n" +
                    "Nome: " + getInquilino().getNome() + "\n" +
                    "Telefone: " + getInquilino().getTelefone() + "\n" +
                    "Email: " + getInquilino().getEmail() + "\n";
        }

        return info;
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
