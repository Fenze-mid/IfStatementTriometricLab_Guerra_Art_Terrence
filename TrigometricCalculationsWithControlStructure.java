/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trigometric.calculations.with.control.structure;

import java.util.Scanner;
import static java.lang.Math.*;

public class TrigometricCalculationsWithControlStructure {
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
       
        System.out.println("   Trigometric Calculator   ");
        System.out.println("1.Problem 1, Trigonometric Function Calculator");
        System.out.println("2.Problem 2, Angle Quadrant Detector");
        System.out.println("3.Problem 3, Right Triangle Problem Solver");
        System.out.println("4.Problem 4, Trigonometric Identity Verifier");
        System.out.println("5.Problem 5, Wave Properties Analyzer");
        System.out.print("Select a Problem (1-5) ");
        int problemChoice = input.nextInt();
        System.out.println("");
        
        if (problemChoice == 1) {
           
            System.out.print("Enter angle in degrees: ");
             double deg = input.nextDouble();
            
            System.out.println("1: Sine 2: Cosine 3: Tangent 4: All Three");
            System.out.print("Choose (1-4): ");
            int choice = input.nextInt();
            
           
            double rad = Math.toRadians(deg);
            
           
            double check = deg % 360;
            if (check < 0) {
                check += 360;
            }
            
            
            boolean badTan = (check >= 89 && check <= 91) || (check >= 269 && check <= 271);
            
            System.out.println("");
            
            
            if (choice == 1 || choice == 4) {
                System.out.println("Sine: " + Math.sin(rad));
            }
            if (choice == 2 || choice == 4) {
                System.out.println("Cosine: " + Math.cos(rad));
            }
            if (choice == 3 || choice == 4) {
                if (badTan) {
                    System.out.println("Warning: Tangent is undefined at this angle!");
                } else {
                    System.out.println("Tangent: " + Math.tan(rad));
                }
            }
            if (choice < 1 || choice > 4) {
                System.out.println("Invalid choice.");
            }
        }
        
        
        else if (problemChoice == 2) {
           
            System.out.print("enter angle: ");
            double a = input.nextDouble(); 

            
            a = a % 360;
          
            if (a < 0) {
                a += 360;
            }

            System.out.println("normalized: " + a);
            System.out.println("");
               
            if (a == 0) {
                System.out.println("On positive x axis sin: 0 cos: + tan: 0");
            } else if (a == 90) {
                System.out.println("On positive y axis sin: + cos: 0 tan: undefined");
            } else if (a == 180) {
                System.out.println("On negative x axis sin: 0 cos: - tan: 0");
            } else if (a == 270) {
                System.out.println("On negative y axis sin: - cos: 0 tan: undefined");
            } 
            // check which quadrant block it falls into
            else if (a > 0 && a < 90) {
                System.out.println("Quad 1 sin is + cos is + tan is +");
            } else if (a > 90 && a < 180) {
                System.out.println("Quad 2 sin is + cos is - tan is -");
            } else if (a > 180 && a < 270) {
                System.out.println("Quad 3 sin is - cos is - tan is +");
            } else if (a > 270 && a < 360) {
                System.out.println("Quad 4 sin is - cos is + tan is -");
            }
        }
        
        else if (problemChoice == 3) {
            System.out.println("Problem 3 placeholder");
        } else if (problemChoice == 4) {
            System.out.println("Problem 4 placeholder");
        } else if (problemChoice == 5) {
            System.out.println("Problem 5 placeholder");
        } else {
            System.out.println("Invalid selection.");
        }
        
      input.close();
      
    }
    
}
