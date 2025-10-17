package org.gft.imobiliaria.repository;

import org.gft.imobiliaria.model.Imovel;

import java.util.List;

public interface IImovelRepository {
    boolean salvar(Imovel imovel);
    boolean deletar(Imovel imovel);
    List<Imovel> buscarTodos();

    Imovel buscarPorNumero(String numero);

     void atualizar(Imovel imovelAtualizado);
}
