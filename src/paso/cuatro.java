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
public class cuatro {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        String name;
        
        System.out.println("Enter your name!");
        name = input.nextLine();
        System.out.println("Hello " + name + "!");
        
        String surname;
        int age;
        double height;
        
        System.out.println("Enter your age! ");
        age = Integer.parseInt(input.nextLine());
        
        System.out.println("Enter your height! ");
        height = Double.parseDouble(input.nextLine());
        
        System.out.println("Enter your surname! ");
        surname = input.nextLine();
        
        System.out.println("Hello " + name + " " + surname + "!");
        System.out.println("Your age is " + age + "!");
        System.out.println("Your height is " + height + "!");
    }
}