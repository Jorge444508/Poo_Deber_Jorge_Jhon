package pkgAnimal;

public abstract class Animal {
    private int Id;
    private String nombre;
    private int edad;
    private Double peso;
    private int energia;
    private String Abitad;
    private int cantidadAlimentos;

    public Animal(int id, String nombre, int edad, Double peso, int energia, String abitad, int cantidadAlimentos) {
        Id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.energia = energia;
        Abitad = abitad;
        this.cantidadAlimentos = cantidadAlimentos;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public String getAbitad() {
        return Abitad;
    }

    public void setAbitad(String abitad) {
        Abitad = abitad;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public int getCantidadAlimentos() {
        return cantidadAlimentos;
    }

    public void setCantidadAlimentos(int cantidadAlimentos) {
        this.cantidadAlimentos = cantidadAlimentos;
    }

    public abstract void emitirSonido();
}
