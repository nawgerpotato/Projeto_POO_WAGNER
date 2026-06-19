package org.example;

import java.util.HashMap;
import java.util.Map;

public class Carrinho {
    private Map<Integer, Produto> catalogo = new HashMap<>();
    private Map<Produto, Integer> item = new HashMap<>();

    public void listrCatalogo (){
        System.out.println("|======== PRODUTOS DISPONIVEIS ========|");
        for (Map.Entry<Integer,Produto> entrada : catalogo.entrySet()){
            Produto produto = entrada.getValue();
            System.out.println("ID: " + produto.getId() + " | " + produto.getNome() + " | R$ " + String.format("%.2f", produto.getPreco()));
        }
    }

    public void cadastrarNovoProduto (Produto produto){
        catalogo.put(produto.getId(), produto);
        System.out.println("Produto cadastrado: " + produto.getNome());
    }

    public Produto buscaProdutoId (int id){
        Produto produtoEncontrado = catalogo.get(id);
        return produtoEncontrado;
    }

    public void adicionarAoCarrinho (int idProduto, int quantidade){
        Produto produto = buscaProdutoId(idProduto);

        if(produto == null){
            System.out.println("Produto não encontrado no catalogo! ");
            return;
        }
        if(item.containsKey(produto)){
            int quantidadeAtual = item.get(produto);
            int novaQuantidade = quantidadeAtual + quantidade;
            item.put(produto,novaQuantidade);
        } else {
            item.put(produto,quantidade);
        }
        System.out.println(quantidade + " unidade(s) de " + produto.getNome() + " adicionado(s) ao carrinho! ");
    }

    public void removerProduto (int idProduto) {
        Produto produto = buscaProdutoId(idProduto);

        if(produto == null){
            System.out.println("Produto não encontrado no catalogo! ");
            return;
        }
        if(item.containsKey(produto)){
            item.remove(produto);
            System.out.println(produto.getNome() + " removido do carrinho! ");
        } else {
            System.out.println("Esse produto não estava no carrinho! ");
        }


    }

    public double calcularTotalCarrinho (){
        double total = 0;

        for(Map.Entry<Produto,Integer> entrada : item.entrySet()){
            Produto produto = entrada.getKey();
            int quantidade = entrada.getValue();

            double subtotal = produto.getPreco() * quantidade;
            total = total + subtotal;
        }

        return total;
    }

    public void listarItensCarrinho (){
        System.out.println("======== Itens no carrinho ========");

        for(Map.Entry<Produto,Integer> entrada : item.entrySet()){
            Produto produto = entrada.getKey();
            int quantidade = entrada.getValue();
            System.out.println(produto.getNome() + " | Quantidade: " + quantidade + " | Preço por unidade: " + produto.getPreco());
        }

        System.out.printf("Valor total: R$ %.2f\n", calcularTotalCarrinho());
    }

    public void esvaziarCarrinho(){
        item.clear();
        System.out.println("Carrinho vazio! ");
    }

}
