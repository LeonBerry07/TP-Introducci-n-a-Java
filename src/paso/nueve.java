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
public class nueve {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        String name;
        
        System.out.println("Ingresa tu nombre: ");
        name = input.nextLine();
        
        System.out.println("Hola, " + name);
        
    }
    
    /*public class ErrorEjemplo {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);      EXPLICACIÓN DEL ERROR
            System.out.print("Ingresa tu nombre: ");       ".nextInt()" se utiliza para capturar
            String nombre = scanner.nextInt(); // ERROR    numeros enteros, lo que queremos capturar
            System.out.println("Hola, " + nombre);         es una cadena de texto
        }                                                  por eso hay que usar ".nextLine()"
    }*/
}