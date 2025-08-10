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
public class Socio {
    //Clase del socio
    private String id;
    private String nombre;
    private boolean membresiaActiva;
  
    public Socio(String id, String nombre, boolean membresiaActiva) {
        this.id = id;
        this.nombre = nombre;
        this.membresiaActiva = membresiaActiva;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isMembresiaActiva() {
        return membresiaActiva;
    }

    public void setMembresiaActiva(boolean membresiaActiva) {
        this.membresiaActiva = membresiaActiva;
    }
    //creamos la clase para mostrar la informacion del socio
    public void mostrarInfo() {
        String estado = membresiaActiva ? "Sí" : "No";
        String mensaje = "ID: " + id + "\nNombre: " + nombre + "\nMembresía activa: " + estado;
        JOptionPane.showMessageDialog(null, mensaje, "Información del Socio", JOptionPane.INFORMATION_MESSAGE);
    }
}