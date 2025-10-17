package org.gft.imobiliaria.service;

import org.gft.imobiliaria.model.Imovel;
import org.gft.imobiliaria.repository.IImovelRepository;
import org.gft.imobiliaria.repository.ImovelRepositoryImpl;

import java.util.List;

public class ImovelServiceImpl implements IImovelService {

    private final IImovelRepository imovelRepository = new ImovelRepositoryImpl();


    @Override
    public boolean cadastrarImovel(Imovel imovel) {
        return imovelRepository.salvar(imovel);
    }

    @Override
    public List<Imovel> listarImoveis() {
        return imovelRepository.buscarTodos();
    }

    @Override
    public boolean deletarImovelPorNumero(String numero) {
        Imovel imovel = imovelRepository.buscarPorNumero(numero);
        if (imovel != null) {
            return imovelRepository.deletar(imovel);
        }
        return false;

    }
}
