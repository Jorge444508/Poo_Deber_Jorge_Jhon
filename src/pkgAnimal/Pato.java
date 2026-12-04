package pkgAnimal;

public class Pato extends Animal implements Nadador, Volador, Caminante{

    public Pato(int id, String nombre, int edad, Double peso, int energia, String abitad, int cantidadAlimentos) {
        super(id, nombre, edad, peso, energia, abitad, cantidadAlimentos);
    }

    @Override
    public void emitirSonido() {
        System.out.println("Cuac");
    }

    @Override
    public void volar(){
        System.out.println("Vuelo");
    }

    @Override
    public void nadar(){
        System.out.println("Nado");
    }

    @Override
    public void caminar() {
        System.out.println("Caminando");
    }
}
