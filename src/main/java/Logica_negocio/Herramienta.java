/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_negocio;

/**
 *
 * @author 1064429868
 */
public class Herramienta {
    public String nombre_h;
    private String id;

    public Herramienta() {
    }

    public Herramienta(String nombre_h, String id) {
        this.nombre_h = nombre_h;
        this.id = id;
    }

    public String getNombre_h() {
        return nombre_h;
    }

    public void setNombre_h(String nombre_h) {
        this.nombre_h = nombre_h;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
    
}
