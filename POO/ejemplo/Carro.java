public class Carro extends Vehiculo{
    public Carro(String marca, String matricula) {
        super(marca, matricula);
    }

    @Override
    public void andar() {
        System.out.println("El carro está andando");
    }
}
