package Desafio03Java10X;

import java.util.Scanner;

public class NinjaTeste {
    public static void main(String[] args) {


        System.out.println("--------> CADASTRO DE NINJAS DO CLÃ UCHIHA <--------"  );
        System.out.println("                                                      ");
        System.out.println("               --------> MENU <--------               ");
        System.out.println("                                                      ");
        System.out.println("Escolha Uma Opção Abaixo:"                             );
        System.out.println("                                                      ");

        //AQUI O USUÁRIO ESCOLHE A OPCAO
        Scanner menuNinja = new Scanner(System.in);
        int escolherOpcoes = 0;
        int ninjasCadastrados = 0;
        int quantidadeNinjas = 5;
        int numeroDeHabilidades = 1;

        //CRIANDO O ARRAY PARA FAZER A LISTA DE NINJAS...
        Ninja[] ninja = new Ninja[quantidadeNinjas];


        while (escolherOpcoes != 4){

            System.out.println("1 - Adicionar Ninjas");
            System.out.println("2 - Exibir Lista de Ninjas");
            System.out.println("3 - Atualizar Habilidades Especiais");
            System.out.println("4 - Sair <<<");

            //UM OUTRO SCANNER AQUI...
            escolherOpcoes = menuNinja.nextInt();

            //AQUI TO FAZENDO ELE PULAR UMA LINHA -> UM ERRO CLÁSSICO DO SCANNER HAHA
            menuNinja.nextLine();


            switch (escolherOpcoes){

                case 1:
                    if (ninjasCadastrados < quantidadeNinjas){
                        System.out.println("                                      ");
                        System.out.println("Cadastre o Nome do Seu Ninja Aqui:    ");

                        //PUXEI O ARRAY ABAIXO PARA SER ADICIONADO MAIS UM NINJA ATRAVÉS DO SCANNER
                        Uchiha novoNinja = new Uchiha();

                        //PUXEI UM OUTRO SCANNER AQUI...
                        novoNinja.nome = menuNinja.nextLine();
                        ninja[ninjasCadastrados] = novoNinja;

                        //SOMANDO MAIS UM NINJA NA MINHA LISTA
                        ninjasCadastrados++;

                        //ADICIONANDO A IDADE ABAIXO
                        System.out.println("Digite a Idade do Ninja: ");
                        novoNinja.idade = menuNinja.nextInt();

                        //essencial para PULAR UMA LINHA depois do .nextInt() <<<
                        menuNinja.nextLine();

                        System.out.println("Qual Missão Foi Atribuída a Este Ninja?: ");
                        novoNinja.missao = menuNinja.nextLine();

                        System.out.println("Qual Nível de Dificiculdade Foi Considerado Nessa Missão?: ");
                        novoNinja.nivelDificuldade = menuNinja.nextLine();

                        System.out.println("Qual o Status da Missão?: ");
                        novoNinja.statusMissao = menuNinja.nextLine();

                        System.out.println("Qual é a Habilidade Especial do Ninja Cadastrado?: ");
                        novoNinja.habilidadeEspecial = menuNinja.nextLine();
                        System.out.println("Informações Adicionadas Com Sucesso ;)");
                        System.out.println("                                      ");
                    } else{
                        System.out.println("A Lista já EXERCEU o Limite de Ninjas Cadastrados!!");
                    }
                break;

                    //aqui EXIBE TODOS os Ninjas cadastrados <<<
                case 2:
                    if (ninjasCadastrados == 0){
                        System.out.println("Nenhum Ninja Encontrado...");
                    } else {
                        System.out.println("======= LISTA DE NINJAS DO CLÃ UCHIHA =======");
                        System.out.println("                                        ");

                        for (int i = 0; i < ninjasCadastrados; i++) {
                            ninja[i].mostrarInformacoes();
                            System.out.println("------------------------------------");
                            System.out.println("                                    ");
                        }
                    }
                break;

                case 3:
                    System.out.println("3 - Atualizar Habilidades Especiais");
                    System.out.println("                                   ");
                    System.out.println("3 - Qual Habilidade Deseja Atualizar?");
                    System.out.println("                                   ");
                    for (int i = 0; i < ninjasCadastrados ; i++) {
                        //abaixo criei um CAST
                        Uchiha cast01 = (Uchiha) ninja[i];
                        System.out.println("Habilidade " + numeroDeHabilidades++ + " -> " + cast01.habilidadeEspecial);
                    }

                    numeroDeHabilidades = 1;

                    int habilidadeEscolhida = menuNinja.nextInt();
                    menuNinja.nextLine();

                    Uchiha cast02 = (Uchiha) ninja[habilidadeEscolhida - 1];
                    System.out.println("                                       ");
                    System.out.println("Digite a Sua Nova Habilidade Especial: ");
                    cast02.habilidadeEspecial = menuNinja.nextLine();
                    System.out.println("                                       ");
                    System.out.println("Habilidade Adicionada Com Sucesso!!"    );
                    System.out.println("                                       ");
                    break;


                case 4:
                    System.out.println("Estamos Encerrando o Programa <<<");

                    menuNinja.close();
                    return;

                default:
                    System.out.println("Número Inválido, Tente Novamente!");


            }
        }
    }
}

      //primeiro parte do DESAFIO que foi pedido <<<

        /*//UM OBJETO CRIADO
        Uchiha Itachi = new Uchiha();
        Itachi.nome = "Itachi Uchiha";
        Itachi.idade = 24;
        Itachi.missao = "Capturar o Pain";
        Itachi.nivelDificuldade = "Nível ´A`";
        Itachi.statusMissao = "Em andamento";
        Itachi.habilidadeEspecial = "Amaterasu";
        Itachi.mostrarInformacoes();*/
