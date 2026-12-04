package pkgAnimal;

public class Orca extends Animal implements Nadador {
    public Orca(int id, String nombre, int edad, Double peso, int energia, String abitad, int cantidadAlimentos) {
        super(id, nombre, edad, peso, energia, abitad, cantidadAlimentos);
    }

    @Override
    public void emitirSonido() {
        System.out.println("iiiiii-uuuuu");
    }

    @Override
    public void nadar(){
        System.out.println("Nado");
    }
}
