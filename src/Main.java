import pkgAnimal.*;

import java.awt.*;
import java.util.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        List<Animal> animales=new ArrayList<>();
        Map<Integer,Animal> BusquedaID=new HashMap<>();
        Map<String,Animal> BusquedaNombre=new HashMap<>();
        int opcion;
        int ides=100;
        do {
            System.out.println("==Menu==");
            System.out.println("1.-Registrar animales");
            System.out.println("2.-Mostrar todos los animales");
            System.out.println("3.-Buscar Animal por Id");
            System.out.println("4.-Buscar animal por nombre");
            System.out.println("5.-MOdificar informacion de un Animal");
            System.out.println("6.-Borrar animal");
            System.out.println("7.-Escuchar sonido");
            System.out.println("0.-Salir");
            opcion=sc.nextInt();
            switch (opcion){
                //me tarde en hacer estas partes 3 casi 4 Horas esta muy largo ing :(((
                case 1:
                    //esta parte es solo copia y pega ya que es lo mismo para todos

                    sc.nextLine();
                    System.out.println("LISTA DE ANIMALES A AGREGAR");
                    System.out.println("1. Aguila");
                    System.out.println("2. Avestruz");
                    System.out.println("3. Cisne");
                    System.out.println("4. Cocodrilo");
                    System.out.println("5. Delfin");
                    System.out.println("6. Flamenco");
                    System.out.println("7. Foca");
                    System.out.println("8. Ganso");
                    System.out.println("9. Hipopotamo");
                    System.out.println("10. Murcielago");
                    System.out.println("11. Orca");
                    System.out.println("12. Ornitorrinco");
                    System.out.println("13. Oso");
                    System.out.println("14. Pato");
                    System.out.println("15. Pelicano");
                    System.out.println("16. Perro");
                    System.out.println("17. Pinguino");
                    System.out.println("18. Tiburon");
                    System.out.println("19. Tortuga");

                    String opcionn = sc.nextLine();

                    if (opcionn.equals("1")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Aguila(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Aguila(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Aguila(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("2")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Avestruz(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Avestruz(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Avestruz(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("3")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Cisne(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Cisne(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Cisne(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("4")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Cocodrilo(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Cocodrilo(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Cocodrilo(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("5")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Delfin(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Delfin(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Delfin(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("6")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Flamenco(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Flamenco(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Flamenco(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("7")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Foca(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Foca(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Foca(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("8")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Ganso(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Ganso(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Ganso(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("9")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Hipopotamo(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Hipopotamo(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Hipopotamo(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("10")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Murcielago(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Murcielago(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Murcielago(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("11")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Orca(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Orca(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Orca(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("12")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Ornitorrinco(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Ornitorrinco(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Ornitorrinco(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("13")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Oso(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Oso(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Oso(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("14")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Pato(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Pato(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Pato(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("15")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Pelicano(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Pelicano(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Pelicano(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("16")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Perro(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Perro(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Perro(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("17")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Pinguino(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Pinguino(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Pinguino(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("18")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Tiburon(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Tiburon(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Tiburon(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else if (opcionn.equals("19")) {
                        System.out.println("Ingrese el nombre del animal:");
                        String nombre = sc.nextLine();
                        System.out.println("Ingrese la edad:");
                        int edad = sc.nextInt();
                        System.out.println("Ingrese el peso:");
                        double peso = sc.nextDouble();
                        System.out.println("Ingrese la energia:");
                        int energia = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingrese el habitat:");
                        String habitat = sc.nextLine();
                        System.out.println("Ingrese la cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        int idesito = ides;
                        ides++;
                        animales.add(new Tortuga(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaID.put(idesito,new Tortuga(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));
                        BusquedaNombre.put(nombre,new Tortuga(idesito,nombre,edad,peso,energia,habitat,cantidadAlimentos));

                    } else {
                        System.out.println("Opcion no valida");
                    }
                    break;
                case 2:
                    sc.nextLine();
                    System.out.println("Todos los animales registrados:");
                    for (Animal a: animales){
                        System.out.println("Id: "+a.getId());
                        System.out.println("Nombre: "+a.getNombre());
                        System.out.println("Edad: "+a.getEdad());
                        System.out.println("Peso: "+a.getPeso()+"KG");
                        System.out.println("Energia: "+a.getEnergia());
                        System.out.println("Habitad: "+a.getAbitad());
                        System.out.println("cantidad Alimentos: "+a.getCantidadAlimentos());
                        System.out.println("==================================0");
                    }
                    break;
                case 3:
                    sc.nextLine();
                    System.out.println("Ingrese el ID del animal a buscar si no sabe cual es verifique en el 2 apartado:");
                    int idBuscarrr=sc.nextInt();
                    Animal encontrado=BusquedaID.get(idBuscarrr);
                    if (encontrado!=null){
                        System.out.println("Enconttrado: ");
                        System.out.println(encontrado.getNombre()+", "+encontrado.getId()+", "+encontrado.getAbitad());
                    }else {
                        System.out.println("No encontrado");
                    }
                    break;
                case 4:
                    sc.nextLine();
                    System.out.println("Ingrese el NOMBRE del animal a buscar si no sabe cual es verifique en el 2 apartado:");
                    String nombreB=sc.nextLine();
                    Animal encontra=BusquedaNombre.get(nombreB);
                    if (encontra!=null){
                        System.out.println("Enconttrado: ");
                        System.out.println(encontra.getNombre()+", "+encontra.getId()+", "+encontra.getAbitad());
                    }else {
                        System.out.println("No encontrado");
                    }
                    break;
                case 5:
                    sc.nextLine();
                    System.out.println("Ingrese el ID del animal que desea modificar:");
                    int idModificar = sc.nextInt();

                    Animal modificar = BusquedaID.get(idModificar);

                    if (modificar != null) {
                        sc.nextLine();

                        System.out.println("Ingrese el nuevo nombre:");
                        String nombre = sc.nextLine();

                        System.out.println("Ingrese la nueva edad:");
                        int edad = sc.nextInt();

                        System.out.println("Ingrese el nuevo peso:");
                        double peso = sc.nextDouble();

                        System.out.println("Ingrese la nueva energia:");
                        int energia = sc.nextInt();

                        sc.nextLine();
                        System.out.println("Ingrese el nuevo habitat:");
                        String habitat = sc.nextLine();

                        System.out.println("Ingrese la nueva cantidad de alimentos:");
                        int cantidadAlimentos = sc.nextInt();

                        modificar.setNombre(nombre);
                        modificar.setEdad(edad);
                        modificar.setPeso(peso);
                        modificar.setEnergia(energia);
                        modificar.setAbitad(habitat);
                        modificar.setCantidadAlimentos(cantidadAlimentos);

                        System.out.println("Animal modificado correctamente");

                    } else {
                        System.out.println("Animal no encontrado");
                    }
                    break;
                case 6:
                    sc.nextLine();
                    System.out.println("Ingrese el ID del animal que desea borrar:");
                    int idBorrar = sc.nextInt();

                    Animal borrar = BusquedaID.get(idBorrar);

                    if (borrar != null) {
                        animales.remove(borrar);
                        BusquedaID.remove(idBorrar);
                        BusquedaNombre.remove(borrar.getNombre());

                        System.out.println("Animal eliminado correctamente");
                    } else {
                        System.out.println("Animal no encontrado");
                    }
                    break;
                case 7:
                    sc.nextLine();
                    System.out.println("Sonido de los animales:");
                    for (Animal a: animales){
                        System.out.println("Nombre: "+a.getNombre());
                        a.emitirSonido();
                        System.out.println("====================");
                    }
                    break;
                //Asta Aqui echo por Jorge Navarrete Alias Seven :3
                case 0:
                    System.out.println("Saliendo....");
                    break;
            }
        }while (opcion!=0);

    }
}