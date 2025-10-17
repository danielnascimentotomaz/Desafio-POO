package org.gft.imobiliaria.exception;

public class ImovelNaoEncontradoException extends RuntimeException{

    public ImovelNaoEncontradoException(String numero) {
        super("Imovel com numero " + numero + " nao encontrado!");
    }

}
