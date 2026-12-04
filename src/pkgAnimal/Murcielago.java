package pkgAnimal;

public class Murcielago extends Animal implements Volador{
    public Murcielago(int id, String nombre, int edad, Double peso, int energia, String abitad, int cantidadAlimentos) {
        super(id, nombre, edad, peso, energia, abitad, cantidadAlimentos);
    }

    @Override
    public void emitirSonido() {
        System.out.println(" ¡Kii! ¡Kii! ");
    }

    @Override
    public void volar() {
        System.out.println("Vuela");
    }
}
