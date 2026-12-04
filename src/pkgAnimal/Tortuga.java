package pkgAnimal;

public class Tortuga extends Animal implements Nadador, Caminante{
    public Tortuga(int id, String nombre, int edad, Double peso, int energia, String abitad, int cantidadAlimentos) {
        super(id, nombre, edad, peso, energia, abitad, cantidadAlimentos);
    }

    @Override
    public void emitirSonido() {
        System.out.println("aaaah");
    }

    @Override
    public void nadar() {
        System.out.println("Nada");
    }

    @Override
    public void caminar() {
        System.out.println("Camina");
    }
}
