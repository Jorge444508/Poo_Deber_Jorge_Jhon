package pkgAnimal;

public class Flamenco extends Animal implements Volador, Caminante {
    public Flamenco(int id, String nombre, int edad, Double peso, int energia, String abitad, int cantidadAlimentos) {
        super(id, nombre, edad, peso, energia, abitad, cantidadAlimentos);
    }

    @Override
    public void emitirSonido() {
        System.out.println("ka-ha");
    }

    @Override
    public  void volar(){
        System.out.println("Vuelo");
    }

    @Override
    public void caminar(){
        System.out.println("Camino");
    }
}
