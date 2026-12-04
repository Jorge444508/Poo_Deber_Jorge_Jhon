package pkgAnimal;

public class Tiburon extends Animal implements Nadador {
    public Tiburon(int id, String nombre, int edad, Double peso, int energia, String abitad, int cantidadAlimentos) {
        super(id, nombre, edad, peso, energia, abitad, cantidadAlimentos);
    }

    @Override
    public void emitirSonido() {
        System.out.println("rawr");
    }

    @Override
    public void nadar(){
        System.out.println("Nado");
    }
}
