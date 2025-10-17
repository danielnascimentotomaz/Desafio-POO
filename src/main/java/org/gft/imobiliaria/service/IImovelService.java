package org.gft.imobiliaria.service;

import org.gft.imobiliaria.model.Imovel;

import java.util.List;

public interface IImovelService {

     boolean cadastrarImovel(Imovel imovel);
     List<Imovel> listarImoveis();
     boolean deletarImovelPorNumero(String numero);
     String alugarImovel(String numero);
     String desalugarImovel(String numero);
     Integer calcularAluguelTotal(String numero, int meses);
    String verificarStatus(String numero);








}
