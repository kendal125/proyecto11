/*dw
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main1;

import java.util.Scanner;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author lopez
 */
public class Main1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        // Opcional: inicializar el parqueo si ParqueoApp.main() no se llama primero
        // Aunque Parqueo ya es estático y se inicializa al cargar la clase.
        // Si quieres que el menú de inicialización de ParqueoApp se ejecute,
        // podrías llamar a Parqueo.main(args); aquí o copiar la lógica de inicialización.
        // Para este ejemplo, asumimos que ParqueoApp ya está configurado.
        Scanner sc = new Scanner(System.in);
        GestorSocios gestor = new GestorSocios(100); // Usamos esta clase para manejar socios
        //Bienvenidos al The Kings Box Gym \n"
        int opcion;
        do {
            String menu = "Bienvenidos al The Kings Box Gym \n"
                    +"------------------------------------------------------\n"
                    +"Sistema de principal de Parqueo y GYM \n"
                    +"------------------------------------------------------\n"
                    + "1. Ingresar Vehículo\n"
                    +"------------------------------------------------------\n"
                    + "2. Mostrar Estado del Parqueo\n" // 
                    +"------------------------------------------------------\n"
                    + "3. Gestion de socios\n"
                    +"------------------------------------------------------\n"
                    + "4. Salir\n"
                    +"------------------------------------------------------\n"
                    + "Seleccione una opción:";

            opcion = Integer.parseInt(JOptionPane.showInputDialog(null, menu));

            switch (opcion) {
                    case 1:
                    // Llama al método de la clase Parqueo para ingresar un vehículo
                    Parqueo.ingresarVehiculo();
                    break;
                case 2:
                    // Llama al nuevo método de la clase Parqueo para mostrar la matriz del parqueo
                    Parqueo.mostrarEstadoParqueo();
                    break;
                case 3:
                    gestor.mostrarMenuSocios(); // submenú con gestor de socios  
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema de The King Box Gym ¡Hasta pronto!");
                    break;
                case 5:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema de The King Box Gym ¡Hasta pronto!");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 5);
    }
}
