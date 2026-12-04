package pkgAnimal;

public class Pinguino extends Animal implements Nadador, Caminante{
    public Pinguino(int id, String nombre, int edad, Double peso, int energia, String abitad, int cantidadAlimentos) {
        super(id, nombre, edad, peso, energia, abitad, cantidadAlimentos);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Noot noot");
    }

    @Override
    public void caminar() {
        System.out.println("Camina");
    }

    @Override
    public void nadar() {
        System.out.println("Nada");
    }
}
