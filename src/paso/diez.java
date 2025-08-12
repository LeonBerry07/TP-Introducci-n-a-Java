/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paso;

/**
 *
 * @author bruno
 */                                                    //    Línea           a              b            resultado
public class diez {                                    //      1      sin inicializar sin inicializar sin inicializar
                                                       //      2      sin inicializar sin inicializar sin inicializar
    public static void main(String[] args) {           //      3      sin inicializar sin inicializar sin inicializar
                                                       //      4      sin inicializar sin inicializar sin inicializar
        int a = 5;                                     //      5             5        sin inicializar sin inicializar
        int b = 2;                                     //      6             5              2         sin inicializar
        int resultado = a / b;                         //      7             5              2                2
                                                       //      8             5              2                2
        System.out.println("Resultado: " + resultado); //      9             5              2                2
    }                                                  //      10            5              2                2
}                                                      //      11            5              2                2


                                                       //Al dividir 5 entre 2 debería dar 2.5 
                                                       //pero en este caso el resultado es 2
                                                       //porque se dividen entre dos numeros enteros
                                                       //ninguno se convierte a decimal
                                                       //entonces el resultado es un número entero