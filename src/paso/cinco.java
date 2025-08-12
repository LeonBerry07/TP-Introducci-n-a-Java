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
public class cinco {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int numeroUno;
        int numeroDos;
        
        System.out.println("Ingrese dos numeros enteros para realizar operaciones basicas");
        
        System.out.print("Numero Uno: ");
        numeroUno = input.nextInt();
        
        System.out.print("Numero Dos: ");
        numeroDos = input.nextInt();
        
        int suma = numeroUno + numeroDos;
        int resta = numeroUno - numeroDos;
        int multiplicacion = numeroUno * numeroDos;
        int division = numeroUno / numeroDos;
        
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicacion: " + multiplicacion);
        System.out.println("Division: " + division);
    }   
}