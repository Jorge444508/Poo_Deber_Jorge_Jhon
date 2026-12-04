package pkgAnimal;

public class Delfin extends Animal implements Nadador{
    public Delfin(int id, String nombre, int edad, Double peso, int energia, String abitad, int cantidadAlimentos) {
        super(id, nombre, edad, peso, energia, abitad, cantidadAlimentos);
    }

    @Override
    public void emitirSonido() {
        System.out.println("iih-iih-iih");
    }

    @Override
    public void nadar() {
        System.out.println("Nada");
    }
}
