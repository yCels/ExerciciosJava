package ExercicioArrayList;

import java.util.ArrayList;

public class Main {
   public static void main(String[] args) {
       Pessoa pessoa1 = new Pessoa("Celso",20);
       Pessoa pessoa2 = new Pessoa("Fernando",30);
       Pessoa pessoa3 = new Pessoa("Maria",40);

       ArrayList<Pessoa> listaDePessoa = new ArrayList<Pessoa>();
       listaDePessoa.add(pessoa1);
       listaDePessoa.add(pessoa2);
       listaDePessoa.add(pessoa3);
       System.out.println("Quantia de Pessoa :" + listaDePessoa.size());
       System.out.println("Primeira pessoa da lista: " + listaDePessoa.get(0));
       System.out.println(listaDePessoa);
   }
}
