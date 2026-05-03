/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hospitalxyz;

/**
 *
 * @author UCB10215
 */
public class HospitalXYZ {

    public static void main(String[] args) {
        
        scanner sc = new scanner(System.in);
        Controlador control = new Controlador();
        //System.out.println("Bienvenido al HospitalXYZ");
         try {
            System.out.println("Nombre:");
            String nombre = sc.nextLine();

            System.out.println("Tipo documento:");
            String tipo = sc.nextLine();

            System.out.println("Numero ID:");
            String id = sc.nextLine();

            System.out.println("Fecha nacimiento:");
            String fecha = sc.nextLine();

            System.out.println("Tipo sangre:");
            String sangre = sc.nextLine();

            Paciente p = new Paciente(nombre, tipo, id, fecha, sangre);

            System.out.println("Email:");
            p.setEmail(sc.nextLine());

            System.out.println("Telefono:");
            p.setTelefono(sc.nextLine());

            control.agregarPaciente(p);

            System.out.println("Lista de pacientes:");
            control.listarPacientes();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
    }
    
    
}
