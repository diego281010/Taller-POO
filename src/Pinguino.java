public class Pinguino extends Animal implements Nadador{

    public Pinguino(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void sonido() {
        System.out.println("*Sonido de pinguino*");
    }

    @Override
    public void comer() {
        System.out.println(getNombre() + "come");
    }

    @Override
    public void nadar() {
        System.out.println(getNombre() + " nada");
    }

    @Override
    public void info() {
        System.out.println("\n");
        System.out.println("Pinguino");
        super.info();
        comer();
        sonido();
        nadar();
    }
}
