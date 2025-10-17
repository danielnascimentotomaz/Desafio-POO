package org.gft.imobiliaria.model;

import java.util.Objects;

public abstract class  Imovel {
    protected String endereco;
    protected String numero;
    protected boolean alugado;
    private Proprietario proprietario;
    private double valorAluguel;
    private Inquilino inquilino;



    public Imovel() {
    }



    public Imovel(String endereco, String numero, Proprietario proprietario) {
        this.endereco = endereco;
        this.numero = numero;
        this.alugado = false;
        this.proprietario = proprietario;
        this.inquilino = null;
    }

    public Imovel(String endereco, String numero, Proprietario proprietario, double valorAluguel) {
        this.endereco = endereco;
        this.numero = numero;
        this.alugado = false;
        this.proprietario = proprietario;
        this.valorAluguel = valorAluguel;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Proprietario getProprietario() {
        return proprietario;
    }

    public void setProprietario(Proprietario proprietario) {
        this.proprietario = proprietario;
    }

    public boolean isAlugado() {
        return alugado;
    }

    public void setAlugado(boolean alugado) {
        this.alugado = alugado;
    }


    public double getValorAluguel() {
        return valorAluguel;
    }

    public void setValorAluguel(double valorAluguel) {
        this.valorAluguel = valorAluguel;
    }

    public Inquilino getInquilino() {
        return inquilino;
    }

    public void setInquilino(Inquilino inquilino) {
        this.inquilino = inquilino;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Imovel imovel = (Imovel) o;
        return Objects.equals(endereco, imovel.endereco) && Objects.equals(numero, imovel.numero);
    }

    @Override
    public int hashCode() {
        return Objects.hash(endereco, numero);
    }

    @Override
    public String toString() {
        return "Imovel{" +
                "endereco='" + endereco + '\'' +
                ", numero='" + numero + '\'' +
                ", alugado=" + alugado +
                ", proprietario=" + proprietario +
                '}';
    }

    public abstract String estaAlugado();
    public  abstract Integer calcularAluguel(int meses);

    public String contatoProprietário(){
        String mensagem = """
        Proprietário: %s
        Telefone: %s
        """.formatted(proprietario.getNome(), proprietario.getTelefone());

        return mensagem;

    }



}
