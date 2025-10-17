package org.gft.imobiliaria.repository;

import org.gft.imobiliaria.model.Apartamento;
import org.gft.imobiliaria.model.Casa;
import org.gft.imobiliaria.model.Imovel;
import org.gft.imobiliaria.model.Proprietario;

import java.util.ArrayList;
import java.util.List;

public class ImovelRepositoryImpl implements IImovelRepository{
    private final List<Imovel> imoveis = new ArrayList<>();

    public ImovelRepositoryImpl() {
        Proprietario prop1 = new Proprietario("João Silva", "1111-1111", "12345678900");
        Proprietario prop2 = new Proprietario("Maria Souza", "2222-2222", "98765432100");

        imoveis.add(new Casa("Rua A", "101", prop1));
        imoveis.add(new Apartamento("Av. B", "202", prop2));
    }


    @Override
    public boolean salvar(Imovel imovel) {
        return imoveis.add(imovel);
    }

    @Override
    public boolean deletar(Imovel imovel) {
        return imoveis.remove(imovel);
    }

    @Override
    public List<Imovel> buscarTodos() {
        return new ArrayList<>(imoveis);
    }

    @Override
    public Imovel buscarPorNumero(String numero) {
        return imoveis.stream()
                .filter(imovel -> imovel.getNumero().equalsIgnoreCase(numero))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void atualizar(Imovel imovelAtualizado) {
        for (int i = 0; i < imoveis.size(); i++) {
            Imovel atual = imoveis.get(i);
            if (atual.getNumero().equals(imovelAtualizado.getNumero())) {
                imoveis.set(i, imovelAtualizado);
                break;
            }
        }

    }
}
