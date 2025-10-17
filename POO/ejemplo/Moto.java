public class Moto extends Vehiculo{
    public Moto(String marca, String matricula) {
        super(marca, matricula);
    }

    @Override
    public void andar() {
        System.out.println("La moto está andando");
    }
}
