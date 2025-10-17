package org.gft.imobiliaria.service;

import org.gft.imobiliaria.model.Imovel;

import java.util.List;

public interface IImovelService {

     boolean cadastrarImovel(Imovel imovel);
     List<Imovel> listarImoveis();
     public boolean deletarImovelPorNumero(String numero);
    public String alugarImovel(String numero);
    public String desalugarImovel(String numero);







}
