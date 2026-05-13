public class Pato extends Animal implements Vuelo, Nadador{

    public Pato(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void sonido() {
        System.out.println("*Sonido Pato*");
    }

    @Override
    public void comer() {
        System.out.println(getNombre() + " come");
    }

    @Override
    public void nadar() {
        System.out.println(getNombre() + " nada");
    }

    @Override
    public void volar() {
        System.out.println(getNombre() + " vuela");
    }

    @Override
    public void info() {
        System.out.println("\n");
        System.out.println("Pato");
        super.info();
        comer();
        sonido();
        nadar();
        volar();
    }
}
