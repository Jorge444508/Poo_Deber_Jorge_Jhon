package pkgAnimal;

public class Foca extends Animal implements Nadador{
    public Foca(int id, String nombre, int edad, Double peso, int energia, String abitad, int cantidadAlimentos) {
        super(id, nombre, edad, peso, energia, abitad, cantidadAlimentos);
    }

    @Override
    public void emitirSonido() {
        System.out.println("arf-arf");
    }

    @Override
    public void nadar() {
        System.out.println("Nada");
    }
}
