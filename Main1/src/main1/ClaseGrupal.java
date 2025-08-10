/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main1;

/**
 *
 * @author lopez
 */
public class ClaseGrupal {
   private String nombreClase;
   private String instructor;
   private String horario;
   private int capacidadaxima;
   private int cuposDisponibles;

    public ClaseGrupal() {
    }

    public ClaseGrupal(String nombreClase, String instructor, String horario, int capacidadaxima, int cuposDisponibles) {
        this.nombreClase = nombreClase;
        this.instructor = instructor;
        this.horario = horario;
        this.capacidadaxima = capacidadaxima;
        this.cuposDisponibles = cuposDisponibles;
    }

    public String getNombreClase() {
        return nombreClase;
    }

    public void setNombreClase(String nombreClase) {
        this.nombreClase = nombreClase;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public int getCapacidadaxima() {
        return capacidadaxima;
    }

    public void setCapacidadaxima(int capacidadaxima) {
        this.capacidadaxima = capacidadaxima;//aqui se hizo un if para verificar
        if (cuposDisponibles > capacidadaxima){//los cupos disponibles 
            cuposDisponibles = capacidadaxima;
        }
    }
    public boolean inscribirMiembro(){
        if (cuposDisponibles > 0){
            cuposDisponibles--;
            return true;//aqui dice inscricion exitosa
        }
        return false;//no hay cupos disponibles
    }
    public boolean cancelarInscripcion(){
       if (cuposDisponibles < capacidadaxima) {
            cuposDisponibles++;
            return true; // Cancelación exitosa
        }
        return false; // No había inscripciones para cancelar 
    }

    public int getCuposDisponibles() {
        return cuposDisponibles;
    }

    public void setCuposDisponibles(int cuposDisponibles) {
        this.cuposDisponibles = cuposDisponibles;
    }

    @Override
    public String toString() {
        return "ClaseGrupal{" + "nombreClase=" + nombreClase + ", instructor=" + instructor + ", horario=" + horario + ", capacidadaxima=" + capacidadaxima + ", cuposDisponibles=" + cuposDisponibles + '}';
    }


}
