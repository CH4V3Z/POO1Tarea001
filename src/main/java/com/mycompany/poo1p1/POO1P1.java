/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.poo1p1;

import java.util.Scanner;

/**
 *
 * @author chavez
 */

public class POO1P1 {

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(()-> {
            TriangleForm frm;
            frm = new TriangleForm();
            frm.setLocationRelativeTo(null);
            frm.setVisible(true);
        });
        
//        javax.swing.SwingUtilities.invokeLater(()-> {
//            JFormPrincipal frm;
//            frm = new JFormPrincipal();
//            frm.setLocationRelativeTo(null);
//            frm.setVisible(true);
//        });
        
        


//        Double resultado;
//        Scanner leer = new Scanner(System.in);
//        Double numero1 = readNumber(leer, "Ingrese numero 1:");
//        Double numero2 = readNumber(leer, "Ingrese numero 2:");
//        resultado = numero1 + numero2;
//        System.out.println("El resultado es " + resultado.toString());
        };

    public static Double readNumber(Scanner leer, String label) {
        Double db;
        while (true) {
            try {
                System.out.println(label);
                db = leer.nextDouble();
                return db;
            } catch (Exception e) {
                System.out.println("Error inesperado leyendo");
                leer.next();
            }
        }

    }
}
