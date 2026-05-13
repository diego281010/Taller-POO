public class Aguila extends Animal implements Vuelo{

    public Aguila(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void sonido() {
        System.out.println("*Sonido de aguila*");
    }

    @Override
    public void comer() {
        System.out.println(getNombre() + "come");
    }

    @Override
    public void volar() {
        System.out.println(getNombre() + " vuela");
    }

    @Override
    public void info() {
        System.out.println("\n");
        System.out.println("Aguila");
        super.info();
        sonido();
        comer();
        volar();
    }
}
