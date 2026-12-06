package pkgAnimal;

public abstract class Animal {
    protected int id;
    protected String nombre;
    protected int edad;
    protected double peso;
    protected int energia;
    protected String abitad;
    protected int cantidadAlimentos;

    //Constructor


    public Animal(int id, String nombre, int edad, double peso, int energia, String abitad, int cantidadAlimentos) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.energia = energia;
        this.abitad = abitad;
        this.cantidadAlimentos = cantidadAlimentos;
    }

    //GETERS Y SETTERS
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public String getAbitad() {
        return abitad;
    }

    public void setAbitad(String abitad) {
        this.abitad = abitad;
    }

    public int getCantidadAlimentos() {
        return cantidadAlimentos;
    }

    public void setCantidadAlimentos(int cantidadAlimentos) {
        this.cantidadAlimentos = cantidadAlimentos;
    }

    //metodo personalizado
    public abstract void emitirSonido();

    // CAMBIO: agregar equals y hashCode por ID
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Animal)) return false;
        Animal a = (Animal) o;
        return id == a.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}