import pkgAnimal.*;
import java.util.*;
// CAMBIO: se eliminó "import java.awt.*;" porque no se usaba en el código

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Animal> animales = new ArrayList<>();
        Map<Integer, Animal> BusquedaID = new HashMap<>();
        Map<String, Animal> BusquedaNombre = new HashMap<>();
        int opcion;
        int ides = 100;

        do {
            System.out.println("==Menu==");
            System.out.println("1.-Registrar animales");
            System.out.println("2.-Mostrar todos los animales");
            System.out.println("3.-Buscar Animal por Id");
            System.out.println("4.-Buscar animal por nombre");
            System.out.println("5.-Modificar informacion de un Animal");   // CAMBIO: se corrigió "MOdificar"
            System.out.println("6.-Borrar animal");
            System.out.println("7.-Escuchar sonido");
            System.out.println("0.-Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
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

                    // ═══════════════════════════════════════════════════════════════
                    // CAMBIO IMPORTANTE EN TODOS LOS case 1 (del 1 al 19):
                    // ANTES: se creaban 3 objetos distintos (uno para la lista, otro
                    //        para BusquedaID y otro para BusquedaNombre). Eso hacía que
                    //        modificar/eliminar no afectara a la lista.
                    // AHORA: se crea UN SOLO objeto y se guarda en los 3 contenedores.
                    // También se usó "int idesito = ides++;" que es equivalente a
                    // las 2 líneas anteriores pero más limpio.
                    // ═══════════════════════════════════════════════════════════════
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

                        int idesito = ides++;   // CAMBIO: antes eran 2 líneas, ahora 1
                        Aguila a = new Aguila(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);            // CAMBIO: se reutiliza "a"
                        BusquedaID.put(idesito, a); // CAMBIO: se reutiliza "a"
                        BusquedaNombre.put(nombre, a); // CAMBIO: se reutiliza "a"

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

                        int idesito = ides++;
                        Avestruz a = new Avestruz(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Cisne a = new Cisne(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Cocodrilo a = new Cocodrilo(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Delfin a = new Delfin(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Flamenco a = new Flamenco(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Foca a = new Foca(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Ganso a = new Ganso(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Hipopotamo a = new Hipopotamo(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Murcielago a = new Murcielago(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Orca a = new Orca(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Ornitorrinco a = new Ornitorrinco(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Oso a = new Oso(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Pato a = new Pato(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Pelicano a = new Pelicano(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Perro a = new Perro(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Pinguino a = new Pinguino(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Tiburon a = new Tiburon(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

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

                        int idesito = ides++;
                        Tortuga a = new Tortuga(idesito, nombre, edad, peso, energia, habitat, cantidadAlimentos); // CAMBIO: 1 solo objeto
                        animales.add(a);
                        BusquedaID.put(idesito, a);
                        BusquedaNombre.put(nombre, a);

                    } else {
                        System.out.println("Opcion no valida");
                    }
                    break;

                case 2:
                    sc.nextLine();
                    // CAMBIO: se agregó validación para lista vacía
                    if (animales.isEmpty()) {
                        System.out.println("No hay animales registrados.");
                        break;
                    }
                    System.out.println("Todos los animales registrados:");
                    for (Animal a : animales) {
                        System.out.println("Id: " + a.getId());
                        System.out.println("Nombre: " + a.getNombre());
                        System.out.println("Edad: " + a.getEdad());
                        System.out.println("Peso: " + a.getPeso() + "KG");
                        System.out.println("Energia: " + a.getEnergia());
                        System.out.println("Habitad: " + a.getAbitad());
                        System.out.println("cantidad Alimentos: " + a.getCantidadAlimentos());
                        System.out.println("==================================0");
                    }
                    break;

                case 3:
                    sc.nextLine();
                    System.out.println("Ingrese el ID del animal a buscar si no sabe cual es verifique en el 2 apartado:");
                    int idBuscarrr = sc.nextInt();
                    Animal encontrado = BusquedaID.get(idBuscarrr);
                    if (encontrado != null) {
                        System.out.println("Encontrado: ");   // CAMBIO: se corrigió "Enconttrado"
                        System.out.println(encontrado.getNombre() + ", " + encontrado.getId() + ", " + encontrado.getAbitad());
                    } else {
                        System.out.println("No encontrado");
                    }
                    break;

                case 4:
                    sc.nextLine();
                    System.out.println("Ingrese el NOMBRE del animal a buscar si no sabe cual es verifique en el 2 apartado:");
                    String nombreB = sc.nextLine();
                    Animal encontra = BusquedaNombre.get(nombreB);
                    if (encontra != null) {
                        System.out.println("Encontrado: ");   // CAMBIO: se corrigió "Enconttrado"
                        System.out.println(encontra.getNombre() + ", " + encontra.getId() + ", " + encontra.getAbitad());
                    } else {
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
                        // CAMBIO: se guarda el nombre viejo para actualizar BusquedaNombre
                        // si el usuario cambia el nombre del animal.
                        String nombreViejo = modificar.getNombre();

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

                        // CAMBIO: si el nombre cambió, se actualiza el índice BusquedaNombre.
                        // Antes, el Map seguía apuntando al nombre viejo.
                        if (!nombreViejo.equalsIgnoreCase(nombre)) {
                            BusquedaNombre.remove(nombreViejo);   // CAMBIO: quita la clave vieja
                            BusquedaNombre.put(nombre, modificar); // CAMBIO: agrega la nueva
                        }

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
                        String nombreBorrar = borrar.getNombre();
                        // CAMBIO: antes se usaba animales.remove(borrar), que fallaba
                        // porque "borrar" era un objeto distinto al de la lista.
                        // Ahora se usa removeIf por ID (más seguro y robusto).
                        animales.removeIf(a -> a.getId() == idBorrar); // CAMBIO
                        BusquedaID.remove(idBorrar);
                        BusquedaNombre.remove(nombreBorrar);
                        System.out.println("Animal eliminado correctamente");
                    } else {
                        System.out.println("Animal no encontrado");
                    }
                    break;

                case 7:
                    sc.nextLine();
                    // CAMBIO: se agregó validación para lista vacía
                    if (animales.isEmpty()) {
                        System.out.println("No hay animales registrados.");
                        break;
                    }
                    System.out.println("=== Sonidos de los animales ===");
                    for (Animal a : animales) {
                        // CAMBIO: ahora se muestra también el ID y el TIPO REAL del animal
                        //           (Aguila, Perro, Tiburon, etc.) usando getClass().getSimpleName()
                        System.out.println("ID: " + a.getId() + " | Nombre: " + a.getNombre()
                                + " | Tipo: " + a.getClass().getSimpleName());
                        a.emitirSonido();
                        System.out.println("================================");
                    }
                    break;

                // CAMBIO: se corrigió "Asta Aqui" por "Hasta aquí" en el comentario original
                case 0:
                    System.out.println("Saliendo....");
                    break;

                // CAMBIO: se agregó "default" para avisar de opciones inválidas en el menú
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
        } while (opcion != 0);

        //CAMBIO: se cierra el Scanner al terminar el programa
        sc.close();
    }
}