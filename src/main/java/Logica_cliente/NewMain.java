/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Logica_cliente;

import Logica_negocio.Empleado;
import Logica_negocio.Herramienta;
import java.util.Scanner;

/**
 *
 * @author 1064429868
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String nombre_h = null, id;
    String nombre, apellido, id_e;
    
    Scanner scan = new Scanner(System.in);
        System.out.println("Digite el nombre de la herramienta");
        nombre_h=scan.nextLine();
        System.out.println("Digite el id de la herramienta");
        id=scan.nextLine();
        
        Herramienta objherramienta= new Herramienta(nombre_h, id);
        
        System.out.println("Digite el nombre del empleado");
        nombre=scan.nextLine();
        System.out.println("Digite el apellido del empleado");
        apellido=scan.nextLine();
        System.out.println("Digite el id del empleado");
        id_e=scan.nextLine();
        
        Empleado objempleado= new Empleado(nombre, apellido, id_e, objherramienta);
        
        System.out.println("El nombre del empleado es "+ "\n "+ objempleado.getNombre());
        System.out.println("El apellido del estudiante es "+ "\n "+ objempleado.getApellido());
        System.out.println("la identificacion del empleado es "+ "\n "+ objempleado.getId_e());
        System.out.println("El nombre de la herramienta de el empleado es "+ "\n "+ objempleado.getObjherramienta().getNombre_h());
        System.out.println("el id de la herramienta de el empleado es "+ "\n "+ objempleado.getObjherramienta().getId());
    } 
}
