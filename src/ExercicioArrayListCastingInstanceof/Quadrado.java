package ExercicioArrayListCastingInstanceof;

public class Quadrado implements Forma {
    public double lado;
    public double area;

    public Quadrado(double lado) {
        this.lado = lado;
    }
    @Override
    public void calcularArea() {
        this.area = this.lado * this.lado;
        System.out.println(this.area);

    }
}
