package ExercicioCollections;

public class Titulo  implements Comparable<Titulo>{
     String nome;

    public Titulo(String nome) {
        this.nome = nome;
    }



    @Override
     public int compareTo(Titulo titulo) {
         return titulo.nome.compareTo(this.nome);
     }
}
