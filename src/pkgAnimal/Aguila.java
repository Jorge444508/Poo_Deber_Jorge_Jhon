package pkgAnimal;

public class Aguila extends Animal implements Volador{

    public Aguila(int id, String nombre, int edad, Double peso, int energia, String abitad, int cantidadAlimentos) {
        super(id, nombre, edad, peso, energia, abitad, cantidadAlimentos);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Kiiiii");
    }

    @Override
    public void volar() {
        System.out.println("Vuelo");
    }
}
