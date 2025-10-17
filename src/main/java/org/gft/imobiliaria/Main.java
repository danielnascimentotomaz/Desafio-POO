package org.gft.imobiliaria;


import org.gft.imobiliaria.exception.ImovelJaAlugadoException;
import org.gft.imobiliaria.exception.ImovelNaoEncontradoException;
import org.gft.imobiliaria.model.*;
import org.gft.imobiliaria.service.IImovelService;
import org.gft.imobiliaria.service.ImovelServiceImpl;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final IImovelService imovelService = new ImovelServiceImpl();

    public static void main(String[] args) {
        int opcao;
        do {
            mostrarMenu();
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> cadastrarImovel();
                case 2 -> listarImoveis();
                case 3 -> alugarImovel();
                case 4 -> desalugarImovel();
                case 5 -> deletarImovel();
                case 6 -> calcularAluguel();
                case 7 -> verificarStatusDoImovel();
                case 8 -> cadastrarInquilino();
                case 0 -> System.out.println("Saindo do sistema...");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);




    }


    private static void mostrarMenu() {
        System.out.println("=================================");
        System.out.println("\n===== SISTEMA IMOBILIÁRIO =====");
        System.out.println("=================================");
        System.out.println("1 - Cadastrar imóvel");
        System.out.println("2 - Listar imóveis");
        System.out.println("3 - Alugar imovel");
        System.out.println("4 - Liberar imovel");
        System.out.println("5 - Deletar imovel");
        System.out.println("6 - Calcular valor total do aluguel");
        System.out.println("7 - Verificar status do imovel");
        System.out.println("8 - Cadastrar inquilino");


        System.out.println("0 - Sair");
        System.out.println("=================================");
        System.out.print("Escolha uma opção: ");
    }


    private static void cadastrarImovel() {
        System.out.println("\nQual tipo de imóvel deseja cadastrar?");
        System.out.println("1 - Casa");
        System.out.println("2 - Apartamento");
        System.out.print("Opção: ");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("Digite o endereço: ");
        String endereco = sc.nextLine();
        System.out.print("Digite o número: ");
        String numero = sc.nextLine();
        System.out.print("Nome do proprietário: ");
        String nome = sc.nextLine();
        System.out.print("Telefone do proprietário: ");
        String telefone = sc.nextLine();
        System.out.print("CPF do proprietário: ");
        String cpf = sc.nextLine();

        Proprietario proprietario = new Proprietario(nome, telefone, cpf);
        Imovel imovel = (tipo == 1) ? new Casa(endereco, numero, proprietario) :
                                      new Apartamento(endereco, numero, proprietario);

       imovelService.cadastrarImovel(imovel);

    }



    private static void listarImoveis() {
        System.out.println("========================================");
        System.out.println("Lista de imoveis disponiveis no sistema");
        System.out.println("-----------------------------------------");
        List<Imovel> imoveis = imovelService.listarImoveis();

        for (Imovel x : imoveis) {
            System.out.print(x);
            System.out.println("-----------------------------------------");
        }

    }


    private static void alugarImovel() {
        System.out.println("-----------------------------------------");
        System.out.print("Digite o número do imóvel que deseja alugar: ");
        String numero = sc.nextLine();
        String menssage = imovelService.alugarImovel(numero);

        System.out.println("-----------------------------------------");
        System.out.println(menssage);
        System.out.println("-----------------------------------------");


    }


    private static void desalugarImovel() {
        System.out.println("-----------------------------------------");
        System.out.print("Digite o número do imóvel que deseja liberar: ");
        String numero = sc.nextLine();

        String messagem = imovelService.desalugarImovel(numero);

        System.out.println("-----------------------------------------");
        System.out.println(messagem);
        System.out.println("-----------------------------------------");


    }

    private static void deletarImovel() {
        System.out.println("-----------------------------------------");

        System.out.print("Digite o numero do imovel que deseja deletar: ");
        String numero = sc.nextLine();

        boolean deletado = imovelService.deletarImovelPorNumero(numero);

        if (deletado) {
            System.out.println("Imóvel deletado com sucesso!");
        } else {
            System.out.println("Não foi possível deletar o imóvel. Verifique o número informado.");
        }

    }


    private static void calcularAluguel() {

        System.out.print("Digite o numero do imovel: ");
        String numero = sc.nextLine();

        System.out.print("Digite o numero de meses de locacao: ");
        int meses = sc.nextInt();
        sc.nextLine();


        try {

            int total = imovelService.calcularAluguelTotal(numero,meses);
            System.out.printf("Valor total do aluguel por %d meses: R$ %d%n", meses, total);
        }catch (ImovelNaoEncontradoException e){
            System.out.println( e.getMessage());
        }


    }

    private static void verificarStatusDoImovel(){
        System.out.println("-----------------------------------------");

        System.out.print("Digite o numero do imovel que deseja Verificar se esta disponivel: ");

        String numero = sc.nextLine();

        try {
            String messagem = imovelService.verificarStatus(numero);

            System.out.println("-----------------------------------------");
            System.out.println(messagem);
            System.out.println("-----------------------------------------");

        }catch (ImovelNaoEncontradoException e){
            System.out.println("-----------------------------------------");
            System.out.println(e.getMessage());
            System.out.println("-----------------------------------------");
        }




    }

    private static void cadastrarInquilino() {
        System.out.print("Digite o nome do inquilino: ");
        String nome = sc.nextLine();

        System.out.print("Digite o CPF: ");
        String cpf = sc.nextLine();

        System.out.print("Digite o telefone: ");
        String telefone = sc.nextLine();

        System.out.print("Digite o e-mail: ");
        String email = sc.nextLine();

        System.out.print("Digite o número do imóvel para alugar: ");
        String numeroImovel = sc.nextLine();


        Inquilino inquilino = new Inquilino(nome,cpf,telefone,email);

        try {
            imovelService.cadastrarInquilinoNoImovel(numeroImovel,inquilino);

            System.out.println("-----------------------------------------");
            System.out.println("Inquilino cadastrado com sucesso!");
            System.out.println("-----------------------------------------");

        }catch (ImovelNaoEncontradoException | ImovelJaAlugadoException e){

            System.out.println("-----------------------------------------");
            System.out.println("Error:"+ e.getMessage());
            System.out.println("-----------------------------------------");
        }


    }




}
