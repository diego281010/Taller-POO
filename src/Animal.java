public abstract class Animal {
    private String nombre;
    private int edad;

    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract void sonido();
    public abstract void comer();
    public void info() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }
}
