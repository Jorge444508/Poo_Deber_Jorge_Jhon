package pkgAnimal;

public class Ornitorrinco extends Animal implements Nadador, Caminante {
    public Ornitorrinco(int id, String nombre, int edad, Double peso, int energia, String abitad, int cantidadAlimentos) {
        super(id, nombre, edad, peso, energia, abitad, cantidadAlimentos);
    }

    @Override
    public void emitirSonido() {
        System.out.println("brrr");
    }

    @Override
    public void nadar(){
        System.out.println("Nado");
    }

    @Override
    public void caminar(){
        System.out.println("Camino");
    }
}
