/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paso;

import java.util.Scanner;

/**
 *
 * @author bruno
 */
public class ocho {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int numeroUno;
        int numeroDos;
        
        System.out.println("Ingrese dos numeros enteros para realizar una division");
        
        System.out.print("Numero Uno: ");
        numeroUno = input.nextInt();
        
        System.out.print("Numero Dos: ");
        numeroDos = input.nextInt();
        
        int divisionInt = numeroUno / numeroDos;
        double divisionDoub = (double)numeroUno / numeroDos;
        
        System.out.println("Numero Entero: " + divisionInt);
        System.out.println("Numero Decimal: " + divisionDoub);
    }
}