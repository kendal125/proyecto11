/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main1;

import javax.swing.JOptionPane;

/**
 *
 * @author lopez
 */
import javax.swing.JOptionPane;
//aa
public class Parqueo {

    /* Definimos las dimensiones del parqueo como va a contar con dimensiones de 3 niveles
     * con un total de 3 filas por 5 columnas
     */
    static final int NIVELES = 3; // aqui se colocan las dimensiones de los pisos osea los niveles (G1, G2, G3)
    static final int FILAS = 3; //el total de filas que son 3
    static final int COLUMNAS = 5; //el total de colomnas que son 5

    // En este paso vamos hacer las matrices de los parqueos y el edificio que van a ser staticas
    static Vehiculo[][][] parqueos = new Vehiculo[NIVELES][FILAS][COLUMNAS];

    public static void main(String[] args) {
        // aqui se hace el bucle para la creacion de la matriz que esta compuesta por el for
        for (int k = 0; k < NIVELES; k++) { // Bucle para los niveles
            for (int i = 0; i < FILAS; i++) { //bucle de filas
                for (int j = 0; j < COLUMNAS; j++) { //bucle de columnas
                    parqueos[k][i][j] = null; // null significa espacio libre que no hay vehiculos
                }

            }
        }
        // Aqui se creo un int para el menu
        int opcion;
        do {//abajo tenemos el menu que vamos hacer en el parqueo
            String menu = "Sistema de Parqueo Multi-nivel\n"
                    + "1. Ingresar Vehículo\n"
                    + "2. Sacar Vehículo\n" // Añadimos una opción para sacar vehículos
                    + "3. Mostrar Estado del Parqueo\n"
                    + "4. Salir\n"
                    + "Seleccione una opción:";

            opcion = Integer.parseInt(JOptionPane.showInputDialog(null, menu));
            //se creo un switch que va a recibir la opcion que vamos a elegir
            switch (opcion) {
                case 1:
                    ingresarVehiculo();
                    break;
                case 2:
                    sacarVehiculo(); // Llamada al nuevo método para sacar vehículos
                    break;
                case 3:
                    mostrarEstadoParqueo();
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema de parqueo. ¡Hasta pronto!");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 4); // El bucle termina con la opción 4
    }

    // Método para ingresar un nuevo vehículo al parqueo
    public static void ingresarVehiculo() {
        int nivel = -1; //se hace el rebajo donde se parquea el vehiculo
        int fila = -1;
        int columna = -1;
        boolean entradaValida = false;

        while (!entradaValida) {
            try {
                //Solicitar el nivel al usuario donde va a parquear el vehiculo donde se pide la fila columna y nivel
                nivel = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el nivel del edificio " + (NIVELES - 1) + "del 0 al 2 ")); // cite: 8
                fila = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la fila donde se encuentra el vehiculo 0 al 2 " + (FILAS - 1) + "):")); // 
                columna = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la columna (0 a " + (COLUMNAS - 1) + "):")); 

                // Validar que las coordenadas estén dentro de los límites
                if (nivel >= 0 && nivel < NIVELES
                        && fila >= 0 && fila < FILAS
                        && columna >= 0 && columna < COLUMNAS) {

                    // Verificar si el espacio está ocupado en el nivel seleccionado
                    if (parqueos[nivel][fila][columna] == null) {
                        entradaValida = true;
                    } else {
                        JOptionPane.showMessageDialog(null, "Ese espacio (" + obtenerNombreNivel(nivel) + ", Fila " + fila + ", Columna " + columna + ") ya está ocupado. Elija otro."); // cite: 9
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Nivel, fila o columna fuera de los límites. Intente de nuevo."); // cite: 9
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número."); // 
            }
        }

        JOptionPane.showMessageDialog(null, "Se solicitarán los datos del vehículo para la posición (" + obtenerNombreNivel(nivel) + ", Fila " + fila + ", Columna " + columna + ")"); // cite: 9
        String placa = JOptionPane.showInputDialog(null, "Escriba la placa:"); // 
        String marca = JOptionPane.showInputDialog(null, "Escriba la marca:"); // 
        String modelo = JOptionPane.showInputDialog(null, "Escriba el modelo:"); // 

        // Asigna el objeto Vehiculo a la posición en el nivel, fila y columna seleccionados
        parqueos[nivel][fila][columna] = new Vehiculo(placa, marca, modelo); // 
        JOptionPane.showMessageDialog(null, "Vehículo registrado exitosamente en " + obtenerNombreNivel(nivel) + ", Fila " + fila + ", Columna " + columna + "."); // cite: 9
    }

    //método para sacar un vehículo del parqueo
    public static void sacarVehiculo() {
        int nivel = -1;
        int fila = -1;
        int columna = -1;
        boolean entradaValida = false;

        while (!entradaValida) {
            try {
                nivel = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el nivel del vehículo a sacar (0 a " + (NIVELES - 1) + "):")); // cite: 8
                fila = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la fila del vehículo a sacar (0 a " + (FILAS - 1) + "):")); // cite: 8
                columna = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese la columna del vehículo a sacar (0 a " + (COLUMNAS - 1) + "):")); // cite: 8

                if (nivel >= 0 && nivel < NIVELES
                        && fila >= 0 && fila < FILAS
                        && columna >= 0 && columna < COLUMNAS) {

                    if (parqueos[nivel][fila][columna] != null) {
                        entradaValida = true;
                    } else {
                        JOptionPane.showMessageDialog(null, "Ese espacio (" + obtenerNombreNivel(nivel) + ", Fila " + fila + ", Columna " + columna + ") ya está libre. No hay vehículo para sacar."); // cite: 9
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Nivel, fila o columna fuera de los límites. Intente de nuevo."); // cite: 9
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor, ingrese un número."); // cite: 9
            }
        }

        String placaSacada = parqueos[nivel][fila][columna].getPlaca();
        parqueos[nivel][fila][columna] = null; // Libera el espacio
        JOptionPane.showMessageDialog(null, "Vehículo con placa " + placaSacada + " retirado exitosamente de " + obtenerNombreNivel(nivel) + ", Fila " + fila + ", Columna " + columna + "."); // cite: 9
    }

    // Método para mostrar el estado actual de todos los niveles del parqueo
    public static void mostrarEstadoParqueo() {
        String estadoGeneral = "";

        for (int k = 0; k < NIVELES; k++) { //sobre cada nivel
            String nombreNivel = obtenerNombreNivel(k);
            estadoGeneral += "Estado del Parqueo (" + nombreNivel + "):\n\n";

            // Encabezado de columnas
            estadoGeneral += "    ";
            for (int j = 0; j < COLUMNAS; j++) {
                estadoGeneral += "C" + j + " ";
            }
            estadoGeneral += "\n";

            // Filas y contenido para el nivel actual
            for (int i = 0; i < FILAS; i++) {
                estadoGeneral += "F" + i + " "; // Etiqueta de fila
                for (int j = 0; j < COLUMNAS; j++) {
                    if (parqueos[k][i][j] == null) {
                        estadoGeneral += "[L]"; // 'L' para Libre (disponible)
                    } else {
                        estadoGeneral += "[O]"; // 'O' para Ocupado
                    }
                    estadoGeneral += " "; // Espacio entre celdas
                }
                estadoGeneral += "\n"; // Nueva línea para la siguiente fila
            }
            estadoGeneral += "\n"; // Espacio entre los niveles
        }

        estadoGeneral += "Leyenda: [L] = Libre, [O] = Ocupado\n";
        JOptionPane.showMessageDialog(null, estadoGeneral); //

        // Opcional: mostrar detalles de vehículos ocupados
        String detallesVehiculosGeneral = "Detalles de Vehículos Parqueados:\n\n";
        int vehiculosContadosTotal = 0;

        for (int k = 0; k < NIVELES; k++) {
            String nombreNivel = obtenerNombreNivel(k);
            boolean hayVehiculosEnNivel = false;
            String detallesNivel = "--- Nivel " + nombreNivel + " ---\n";

            for (int i = 0; i < FILAS; i++) {
                for (int j = 0; j < COLUMNAS; j++) {
                    if (parqueos[k][i][j] != null) {
                        vehiculosContadosTotal++;
                        hayVehiculosEnNivel = true;
                        detallesNivel += "Posición (" + nombreNivel + ", Fila " + i + ", Columna " + j + "):\n"
                                + "  Placa: " + parqueos[k][i][j].getPlaca() + "\n" // 
                                + "  Marca: " + parqueos[k][i][j].getMarca() + "\n" // 
                                + "  Modelo: " + parqueos[k][i][j].getModelo() + "\n\n"; // 
                    }
                }
            }
            if (hayVehiculosEnNivel) {
                detallesVehiculosGeneral += detallesNivel;
            }
        }

        if (vehiculosContadosTotal > 0) {
            JOptionPane.showMessageDialog(null, detallesVehiculosGeneral); // cite: 9
        } else {
            JOptionPane.showMessageDialog(null, "No hay vehículos parqueados con detalles para mostrar en ningún nivel."); // cite: 9
        }
    }

    // Método auxiliar para obtener el nombre del nivel (G1, G2, etc.)
    public static String obtenerNombreNivel(int nivelIndex) {
        if (nivelIndex >= 0 && nivelIndex < NIVELES) {
            return "G" + (nivelIndex + 1); // G1, G2, G3...
        }
        return "Nivel Desconocido";
    }

    static boolean asignarEspacio(int nivel, int fila, int col, String id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
