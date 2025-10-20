package POO.Empresa;

public abstract class Empleados {
    
    private String nombre;
    private int salariobase;

    

    public Empleados(String nombre, int salariobase){
        this.nombre = nombre;
        this.salariobase = salariobase;
    }

    public abstract Double calcularSalario();

    public String getMostrarInfo(){
        return("Info Empleado: \nNombre: " + this.nombre + "\nSalario Base: " + this.salariobase);
    }

    public String getNombre(){
        return nombre;
    }

    public int getSalariobase(){
        return salariobase;
    }

}
