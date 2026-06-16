
public abstract  class SerVivo{
    protected String nombre;
    protected int edad;

    public SerVivo(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;

    }
    public abstract void realizarAccion();
    @Override
    public String toString(){
        return "Nombre: " + nombre + ", Edad: " + edad;
    }
}