package ExercicioArrayListCastingInstanceof;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> palavras = new ArrayList<String>();
        palavras.add("A");
        palavras.add("B");
        palavras.add("C");

        for (String palavra : palavras){
            System.out.println(palavra);
        }


        //Cachorro cachorro = new Cachorro();
        //Animal animal = (Animal) cachorro;"""

        Animal animal = new Cachorro();
        if (animal instanceof Cachorro){
            Cachorro cachorro = (Cachorro) animal;
        }else {
            System.out.println("Não é cachorro");
        }

        ArrayList<Produto> produtos = new ArrayList<Produto>();
        Produto produto1 = new Produto("Shampoo",15);
        produtos.add(produto1);
        Produto produto2 = new Produto("Butter",10);
        produtos.add(produto2);
        Produto produto3 = new Produto("Candy",20);
        produtos.add(produto3);
        double precoTotal = 0;
        for (Produto produto :  produtos){
            precoTotal += produto.getPreco();
        }
        double precoFinalMedia = precoTotal / produtos.size();
        System.out.println("Preco medio: " + precoFinalMedia);


        ArrayList<Forma> formas = new ArrayList<>();
        Quadrado quadrado1 = new Quadrado(4);
        formas.add(quadrado1);
        Quadrado quadrado2 = new Quadrado(5);
        formas.add(quadrado2);
        Circulo circulo1 = new Circulo(4);
        formas.add(circulo1);
        Circulo circulo2 = new Circulo(5);
        formas.add(circulo2);
        for (Forma forma : formas){
            forma.calcularArea();
        }

        ContaBancaria contaBancaria1 = new ContaBancaria(1500,1);
        ContaBancaria contaBancaria2 = new ContaBancaria(1400,2);
        ContaBancaria contaBancaria3 = new ContaBancaria(2000,3);
        ArrayList<ContaBancaria> contas = new ArrayList<>();
        contas.add(contaBancaria1);
        contas.add(contaBancaria2);
        contas.add(contaBancaria3);
        double maiorConta=0;
        for (ContaBancaria contaBancaria : contas){
            if(contaBancaria instanceof ContaBancaria && contaBancaria.getSaldo() > maiorConta){
                maiorConta = contaBancaria.getSaldo();
            }
        }
        System.out.println("Maior conta: " + maiorConta);

    }
}
