public class Leon extends Animal{

    public Leon(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void sonido() {
        System.out.println("*Sonido de león*");
    }

    @Override
    public void comer() {
        System.out.println(getNombre() + "come");
    }

    @Override
    public void info() {
        System.out.println("\n");
        System.out.println("León");
        super.info();
        comer();
        sonido();
    }
}
