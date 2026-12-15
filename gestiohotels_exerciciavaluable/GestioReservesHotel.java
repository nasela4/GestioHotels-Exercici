package gestiohotels_exerciciavaluable;

import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * EXERCICI: Gestió de Reserves d'Hotel (Mòdul de Programació — DAM)
 *
 * Esquelet inicial. Implementa TOTA la lògica dins d'aquesta classe
 * (o en altres classes del mateix paquet, sempre que aquesta sigui la
 * classe principal amb el mètode main).
 *    
 * IMPORTANT: no canvies el nom del paquet, el nom del fitxer ni el nom
 * de la classe: les proves automàtiques ho requereixen.
 */
public class GestioReservesHotel {

    // Precios de las habitaciones: Estándar 50€, Suite 100€, Deluxe 150€
    static double preciosHabitacion[]  = {50, 100, 150};

    // Nombres de los tipos de habitación
    static String nombresHabitacion[] = {"Estàndard", "Suite", "Deluxe"};

    // Disponibilidad inicial: Estándar 30, Suite 20, Deluxe 10
    static int habitacionesDisponibles[] = {30, 20, 10};

    // Capacidad total de cada tipo (para calcular ocupadas)
    static int capacidadTotal[] = {30, 20, 10};

    // Precios de los servicios: Desayuno 10€, Gimnasio 15€, Spa 20€, Piscina 25€
    static double preciosServicio[] = {10, 15, 20, 25};

    // Nombres de los servicios
    static String nombresServicio[]  = {"Esmorzar", "Gimnàs", "Spa", "Piscina"};

    // Mapa de reservas: código de reserva con tipo de habitación
    static HashMap<Integer, Integer> reservas = new HashMap<>();

    // Mapa de servicios elegidos por cada reserva: código con lista de indices
    static HashMap<Integer, ArrayList<Integer>> serviciosPorReserva = new HashMap<>();

    // Total con IVA por reserva: código con precio final
    static HashMap<Integer, Double> precioTotalPorReserva = new HashMap<>();

    // Scanner para leer entrada del usuario
    static Scanner entradaUsuario = new Scanner(System.in);

    public static void main(String[] args) {
        int opcionElegida = 0;
        while (opcionElegida != 6) {
            mostrarMenu();
            opcionElegida = entradaUsuario.nextInt();
            gestionarOpcion(opcionElegida);
        }
        System.out.println("Adéu!");
        System.exit(0);
    }

    // Muestra el menú principal con las 6 opciones
    static void mostrarMenu() {
        System.out.println("1. Reservar una habitació");
        System.out.println("2. Liberar una habitació");
        System.out.println("3. Consultar disponibilitat");
        System.out.println("4. Consultar dades d'una reserva");
        System.out.println("5. Consultar reserves per tipus");
        System.out.println("6. Sortir");
        System.out.print("Tria opció: ");
    }

    // Dirige la opción elegida al método correspondiente
    static void gestionarOpcion(int opcionElegida) {
        switch (opcionElegida) {
            case 1:
                reservarHabitacion();
                break;
            case 2:
                liberarHabitacion();
                break;
            case 3:
                consultarDisponibilidad();
                break;
            case 4:
                obtenerReserva();
                break;
            case 5:
                obtenerReservasPorTipo();
                break;
        }
    }






    // Crea una nueva reserva: elige tipo, servicios, calcula precio y genera código
    static void reservarHabitacion() {
        System.out.println("Tipus d'habitació:");
        //use el bulce for porque sé exactamente cuantas iteraciones seran.
        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + ". " + nombresHabitacion[i]
                + " - " + preciosHabitacion[i] + "€ (" + habitacionesDisponibles[i] + " lliures)");
        }
        int tipoHabitacion = entradaUsuario.nextInt() - 1; //asi lo entiende el indice del bucle que empieza en 0,1,2...

        // Comprobar si hay disponibilidad
        if (habitacionesDisponibles[tipoHabitacion] <= 0) {
            System.out.println("No queden habitacions disponibles");
            return;
        }

        // Elegir servicios adicionales
        double precioSinIva = preciosHabitacion[tipoHabitacion];
        ArrayList<Integer> serviciosElegidos = new ArrayList<>();
        System.out.println("Serveis addicionals:");
        for (int i = 0; i < 4; i++) {
            System.out.println((i + 1) + ". " + nombresServicio[i] + " - " + preciosServicio[i] + "€");
        }
        System.out.println("0. Finalitzar");

        int servicioElegido = 1;
        //use el bulce while porque la cantidad de iteraciones no son cuantificables
        while (servicioElegido != 0) {
            servicioElegido = entradaUsuario.nextInt();
            if (servicioElegido >= 1 && servicioElegido <= 4) {
                int indiceServicio = servicioElegido - 1;
                if (!serviciosElegidos.contains(indiceServicio)) {
                    serviciosElegidos.add(indiceServicio);
                    precioSinIva += preciosServicio[indiceServicio];
                }
            }
        }

        // Calcular precio total con ell IVA 21 por ciento
        double precioConIva = calcularPrecioTotal(precioSinIva);

        // Generar código único de 3 dígitos
        int codigoReserva = generarCodigoReserva();

        // Guardar la reserva una vz finalizada
        reservas.put(codigoReserva, tipoHabitacion);
        serviciosPorReserva.put(codigoReserva, serviciosElegidos);
        precioTotalPorReserva.put(codigoReserva, precioConIva);
        habitacionesDisponibles[tipoHabitacion]--;
        //  Mostar los detalles de la reserva
        System.out.println("Reserva creada.");
        System.out.println("Codi de reserva: " + codigoReserva);
        System.out.println("Preu total: " + String.format("%.2f", precioConIva) + "€");
    }

    // Añado el IVA (21%) al precio
    static double calcularPrecioTotal(double precioSinIva) {
        return precioSinIva * 1.21;
    }


  // Genera un código aleatorio de 3 dígitos (100-999) que no esté en uso
    static int generarCodigoReserva() {
        int codigoReserva;
        do {                                        // use el bucle do-while porque necesito que se ejecute y luego compruebo "valide" si esta en uso "si exite"
            codigoReserva = (int) (Math.random() * 900) + 100;
        } while (reservas.containsKey(codigoReserva));
        return codigoReserva;
    }
   

    // Libera una habitación: recibe el código y devuelve la disponibilidad
    static void liberarHabitacion() {
        System.out.print("Codi de reserva: ");
        int codigoReserva = entradaUsuario.nextInt();
        if (!reservas.containsKey(codigoReserva)) {
            System.out.println("Codi de reserva no trobat.");
            return;
        }
        int tipoHabitacion = reservas.get(codigoReserva);
        habitacionesDisponibles[tipoHabitacion]++;
        reservas.remove(codigoReserva);
        serviciosPorReserva.remove(codigoReserva);
        precioTotalPorReserva.remove(codigoReserva);
        System.out.println("Habitació alliberada.");
    }

    // Muestro cuántas habitaciones hay libres  y ocupadas de cada tipo de
    static void consultarDisponibilidad() {
        for (int i = 0; i < 3; i++) {
            int ocupadas = capacidadTotal[i] - habitacionesDisponibles[i];
            System.out.println(nombresHabitacion[i] + ": " + habitacionesDisponibles[i] + " lliures, " + ocupadas + " ocupades");
        }
    }

    // Muestro los detalles de una reserva por su código..
    static void obtenerReserva() {
        System.out.print("Codi de reserva: ");
        int codigoReserva = entradaUsuario.nextInt();
        if (!reservas.containsKey(codigoReserva)) {
            System.out.println("Codi de reserva no trobat.");
            return;
        }
        int tipoHabitacion = reservas.get(codigoReserva);
        ArrayList<Integer> serviciosElegidos = serviciosPorReserva.get(codigoReserva);
        double precioConIva = precioTotalPorReserva.get(codigoReserva);
        //mostrar de forma agadable los detalles al cliente 
        System.out.println("Codi de reserva: " + codigoReserva);
        System.out.println("Tipus: " + nombresHabitacion[tipoHabitacion]);
        System.out.println("Preu total: " + String.format("%.2f", precioConIva) + "€");
        System.out.println("serveis:");
        //Un for-eacho es lo mas adecuado para estaa consulta.
        for (int indiceServicio : serviciosElegidos) {
            System.out.println(" + " + nombresServicio[indiceServicio]);//Para mostarar los datos de forma agadable.
        }
    }

        // Muestro todas las reservas de un tipo de habitación
    static void obtenerReservasPorTipo() {
        System.out.print("Tipus (1 / 2 / 3): ");
        int tipoHabitacion = entradaUsuario.nextInt() - 1;
        System.out.println("Reserves de tipus " + nombresHabitacion[tipoHabitacion] + ":");
        boolean encontrada = false;
        for (int codigoReserva : reservas.keySet()) {
            if (reservas.get(codigoReserva) == tipoHabitacion) {
                encontrada = true;
                double precioConIva = precioTotalPorReserva.get(codigoReserva);
                System.out.println("Codi de reserva: " + codigoReserva + " - " + nombresHabitacion[tipoHabitacion] + " - Preu: " + String.format("%.2f", precioConIva) + "€");   
            }
        }
        if (!encontrada) {
            System.out.println("No hi ha reserves d'aquest tipus.");
        }
    }
}   
