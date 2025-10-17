package org.gft.imobiliaria.service;

import org.gft.imobiliaria.exception.ImovelJaAlugadoException;
import org.gft.imobiliaria.exception.ImovelNaoEncontradoException;
import org.gft.imobiliaria.model.Imovel;
import org.gft.imobiliaria.model.Inquilino;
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


    @Override
    public String alugarImovel(String numero) {
        Imovel imovel = imovelRepository.buscarPorNumero(numero);
        if (imovel == null) {
          return "Imovel nao encontrado.";

        }

        if (imovel.isAlugado()) {
            return "O imovel ja esta alugado.";
        }

        imovel.setAlugado(true);
        imovelRepository.atualizar(imovel);
        return "Imovel alugado com sucesso!";

    }


    @Override
    public String desalugarImovel(String numero) {
        Imovel imovel = imovelRepository.buscarPorNumero(numero);


        if (imovel == null) {
            return "Imovel nao encontrado.";
        }

        if (!imovel.isAlugado()) {
            return "O imovel ja esta disponível.";
        }

        imovel.setAlugado(false);
        imovelRepository.atualizar(imovel);
        return "Imovel liberado com sucesso!";

    }

    @Override
    public Integer calcularAluguelTotal(String numero, int meses) {
        Imovel imovel = imovelRepository.buscarPorNumero(numero);

        if (imovel == null) {
            throw new ImovelNaoEncontradoException(numero);
        }

        return imovel.calcularAluguel(meses);
    }

    @Override
    public String verificarStatus(String numero) {
        Imovel imovel = imovelRepository.buscarPorNumero(numero);
        if (imovel == null) {
            throw new ImovelNaoEncontradoException(numero);
        }

        return imovel.estaAlugado();
    }

    @Override
    public boolean cadastrarInquilinoNoImovel(String numero, Inquilino inquilino) {
        Imovel imovel = imovelRepository.buscarPorNumero(numero);
        if (imovel == null) {
            throw new ImovelNaoEncontradoException(numero);
        }

        if (imovel.isAlugado()){
            throw new ImovelJaAlugadoException("O imovel " + numero + " ja esta alugado!");
        }

        //Adicionar iquilino Imovel
        imovel.setInquilino(inquilino);

        //Alugar Imovel
        imovel.setAlugado(true);

        imovelRepository.atualizar(imovel);

        return true;

    }


}
