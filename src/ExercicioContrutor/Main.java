package ExercicioContrutor;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Produto> listaProduto = new ArrayList<>();
        Produto produto1 = new Produto("Placa de video",1200,5);
        listaProduto.add(produto1);
        Produto produto2 = new Produto("Processador",900,10);
        listaProduto.add(produto2);
        Produto produto3 = new Produto("Ram8g",820,15);
        listaProduto.add(produto3);
        System.out.println(listaProduto);
        System.out.println(listaProduto.get(1));
        ProdutoPerecivel produto4 = new ProdutoPerecivel("maca", 10,20,"2026-8-10");
        System.out.println(produto4);


    }




}
