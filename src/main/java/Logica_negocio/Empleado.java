/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_negocio;

/**
 *
 * @author 1064429868
 */
public class Empleado {
    public String nombre;
    public String apellido;
    private String id_e;
    public Herramienta objherramienta;
    
    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getId_e() {
        return id_e;
    }

    public void setId_e(String id_e) {
        this.id_e = id_e;
    }

    public Herramienta getObjherramienta() {
        return objherramienta;
    }

    public void setObjherramienta(Herramienta objherramienta) {
        this.objherramienta = objherramienta;
    }

    public Empleado(String nombre, String apellido, String id_e, Herramienta objherramienta) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.id_e = id_e;
        this.objherramienta = objherramienta;
    }

    public Empleado() {
    }
    
    
    
}
