package pkgAnimal;

public class Avestruz extends Animal implements Caminante {
    public Avestruz(int id, String nombre, int edad, Double peso, int energia, String abitad, int cantidadAlimentos) {
        super(id, nombre, edad, peso, energia, abitad, cantidadAlimentos);
    }

    @Override
    public void emitirSonido() {
        System.out.println("buuum");
    }

    @Override
    public void caminar(){
        System.out.println("Camino");
    }
}