public class Vehiculo {
    String marca;
    String matricula;

    public Vehiculo(String marca, String matricula) {
        this.marca = marca;
        this.matricula = matricula;
    }

    public void andar() {
        System.out.println("El vehiculo esta andando");
    }
}
