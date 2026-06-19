package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Carrinho carrinho = new Carrinho();

        int escolha = 0;

        while(escolha != 5){

            System.out.println("|======== MENU PARA O CARRINHO ========|");
            System.out.println("|1 -> Ver produtos disponiveis");
            System.out.println("|2 -> Adcionar produto ao carrinho");
            System.out.println("|3 -> Remover produto do carrinho");
            System.out.println("|4 -> Ver carrinho");
            System.out.println("|5 -> Sair");
            System.out.println("|Escolhe uma opções");

            escolha = teclado.nextInt();

            switch (escolha){
                case 1:
                    carrinho.listrCatalogo();
                    break;

                case 2:
                    System.out.print("Digite o ID do produto: ");
                    int idAdicionar = teclado.nextInt();
                    System.out.print("Digite a quantidade: ");
                    int quantidade = teclado.nextInt();
                    carrinho.adicionarAoCarrinho(idAdicionar, quantidade);
                    break;

                case 3:
                    System.out.print("Digite o ID do produto para remover: ");
                    int idRemover = teclado.nextInt();
                    carrinho.removerProduto(idRemover);
                    break;

                case 4:
                    carrinho.listarItensCarrinho();
                    break;

                case 5:
                    System.out.println("Saindo... Obrigado!");
                    break;

                default:
                    System.out.println("Opção inválida! Digite um número entre 1 e 5.");
                    break;
            }
        }

        teclado.close();
    }
}