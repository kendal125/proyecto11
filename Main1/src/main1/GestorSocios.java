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
public class GestorSocios {
    //los atributos para los socios 
    private Socio[] socios;
    private int cantidadActual;
    //constructor
    public GestorSocios(int maxSocios) {
        socios = new Socio[maxSocios];
        cantidadActual = 0;
    }
    //metodo para agregar los socios 
    public boolean agregarSocio(Socio nuevo) {
        if (cantidadActual >= socios.length) return false;
        for (int i = 0; i < cantidadActual; i++) {
            if (socios[i].getId().equalsIgnoreCase(nuevo.getId())) {
                return false; // ya existe
            }
        }
        //aqui se verifica la cantidad de socios y se agrega el nuevo socio
        socios[cantidadActual] = nuevo;
        cantidadActual++;
        return true;
    }
    // metodo para gregar los socios 
    public Socio buscarSocioPorID(String idBuscado) {
        for (int i = 0; i < cantidadActual; i++) {
            if (socios[i].getId().equalsIgnoreCase(idBuscado)) {//aqui con el equalsIgnoreCase no importa si el nombre va en mayuscula o minuscula 
                return socios[i];
            }
        }
        return null;
    }
    //metodo para mostrar los socios
    public void mostrarTodosLosSocios() {
        if (cantidadActual == 0) {
            JOptionPane.showMessageDialog(null, "No hay socios registrados.");
            return;
        }
        //aqui se muestra la lista de los socios si es activo o no
        String lista = "";
        for (int i = 0; i < cantidadActual; i++) {
            Socio s = socios[i];
            lista += "ID: " + s.getId() + ", Nombre: " + s.getNombre()
                   + ", Activa: " + (s.isMembresiaActiva() ? "Sí" : "No") + "\n";
        }

        JOptionPane.showMessageDialog(null, lista, "Lista de socios", JOptionPane.INFORMATION_MESSAGE);//INFORMATION_MESSAGE ese codigo sirve para guardar informacion
    }

    // Aquí se agrega un menu especial para socios el método de menú
    public void mostrarMenuSocios() {
        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                "👤 Menú de Gestión de Socios\n" +
                "1. Agregar socio\n" +
                "2. Buscar socio por ID\n" +
                "3. Ver todos los socios\n" +
                "4. Volver al menú principal"
            ));

            switch (opcion) {
                case 1:
                    String id = JOptionPane.showInputDialog("Ingrese ID del socio:");
                    String nombre = JOptionPane.showInputDialog("Ingrese nombre del socio:");
                    int respuesta = JOptionPane.showConfirmDialog(null, "¿La membresía está activa?", "Membresía", JOptionPane.YES_NO_OPTION);
                    boolean activa = (respuesta == JOptionPane.YES_OPTION);
                    Socio nuevo = new Socio(id, nombre, activa);
                    boolean registrado = this.agregarSocio(nuevo);  // Uso de this para llamar método interno
                    if (registrado) {
                        JOptionPane.showMessageDialog(null, "Socio registrado exitosamente.");
                    } else {
                        JOptionPane.showMessageDialog(null, "No se pudo registrar el socio (¿duplicado o límite alcanzado?).");
                    }
                    break;
                case 2:
                    String idBuscar = JOptionPane.showInputDialog("Ingrese ID del socio a buscar:");
                    Socio socio = this.buscarSocioPorID(idBuscar);
                    if (socio != null) {
                        socio.mostrarInfo();
                    } else {
                        JOptionPane.showMessageDialog(null, "Socio no encontrado.");
                    }
                    break;
                case 3:
                    this.mostrarTodosLosSocios();
                    break;
                case 4:
                    // Volver al menú principal del main
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.");
            }
        } while (opcion != 4);
    }
}