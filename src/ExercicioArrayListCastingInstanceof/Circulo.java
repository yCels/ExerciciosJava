package ExercicioArrayListCastingInstanceof;

public class Circulo implements Forma{
    public double raio;
    public double area;

    public Circulo(double raio) {
        this.raio = raio;
    }
    @Override
    public void calcularArea() {
        this.area = 3.14 * (this.raio * this.raio);
        System.out.println(this.area);

    }
}
