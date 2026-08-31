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
        System.out.println("3.Problem 3, Right Triangle Solver");
        System.out.println("4.Problem 4, Trigonometric Identity Verifier");
        System.out.println("5.Problem 5, Wave Properties Analyzer");
        System.out.print("Select a Problem (1-5): ");
        int problemChoice = input.nextInt();
        System.out.println("");
             
        // PROBLEM 1: TRIGONOMETRIC FUNCTION CALCULATOR
        if (problemChoice == 1) {
            System.out.println("Trigonometric Function Calculator");
            System.out.print("Enter angle in degrees: ");
            double deg = input.nextDouble();
            
            System.out.println("1: Sine 2: Cosine 3: Tangent 4: All Three");
            System.out.print("Choose (1-4): ");
            int choice = input.nextInt();
            
            // Convert angle to radians
            double rad = Math.toRadians(deg);
            double check = deg % 360;
            if (check < 0) {
                check += 360;
            }
            
            // Check if tangent is near an asymptote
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
        
        // PROBLEM 2: ANGLE QUADRANT DETECTOR
        else if (problemChoice == 2) {
            System.out.println("Angle Quadrant Detector");
            System.out.print("enter angle: ");
            double a = input.nextDouble(); 
            // Normalizes its angle 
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
            } else if (a > 0 && a < 90) {
                System.out.println("Quad 1 sin is + cos is + tan is +");
            } else if (a > 90 && a < 180) {
                System.out.println("Quad 2 sin is + cos is - tan is -");
            } else if (a > 180 && a < 270) {
                System.out.println("Quad 3 sin is - cos is - tan is +");
            } else if (a > 270 && a < 360) {
                System.out.println("Quad 4 sin is - cos is + tan is -");
            }
        }
        
        // PROBLEM 3: RIGHT TRIANGLE SOLVER
        else if (problemChoice == 3) {
            System.out.println("Right Triangle Solver");
            System.out.println("1. Two legs");
            System.out.println("2. One side and hypotenuse");
            System.out.println("3. One side and angle");
            System.out.print("Choose option (1-3): ");
            
            int triangleChoice = input.nextInt();
            
            double a, b, c, angleA, angleB, area;  
            if (triangleChoice == 1) {
                System.out.println("Enter first side:");
                a = input.nextDouble();
                System.out.println("Enter second side:");
                b = input.nextDouble();

                if (a <= 0 || b <= 0) {
                    System.out.println("Invalid side length.");
                } else {
                    c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
                    angleA = Math.toDegrees(Math.asin(a / c));
                    angleB = 90 - angleA;
                    area = 0.5 * a * b;

                    System.out.println("Side A: " + a);
                    System.out.println("Side B: " + b);
                    System.out.println("Hypotenuse: " + c);
                    System.out.println("Angle A: " + angleA);
                    System.out.println("Angle B: " + angleB);
                    System.out.println("Angle C: 90");
                    System.out.println("Area: " + area);
                }
            } else if (triangleChoice == 2) {
                System.out.println("Enter side:");
                a = input.nextDouble();
                System.out.println("Enter hypotenuse:");
                c = input.nextDouble();

                if (a <= 0 || c <= a) {
                    System.out.println("Invalid triangle values.");
                } else {
                    b = Math.sqrt(Math.pow(c, 2) - Math.pow(a, 2));
                    angleA = Math.toDegrees(Math.asin(a / c));
                    angleB = 90 - angleA;
                    area = 0.5 * a * b;

                    System.out.println("Side A: " + a);
                    System.out.println("Side B: " + b);
                    System.out.println("Hypotenuse: " + c);
                    System.out.println("Angle A: " + angleA);
                    System.out.println("Angle B: " + angleB);
                    System.out.println("Angle C: 90");
                    System.out.println("Area: " + area);
                }
            } else if (triangleChoice == 3) {
                System.out.println("Enter side:");
                a = input.nextDouble();
                System.out.println("Enter angle:");
                angleA = input.nextDouble();

                if (a <= 0 || angleA <= 0 || angleA >= 90) {
                    System.out.println("Invalid values.");
                } else {
                    double radians = Math.toRadians(angleA);
                    c = a / Math.sin(radians);
                    b = c * Math.cos(radians);
                    angleB = 90 - angleA;
                    area = 0.5 * a * b;

                    System.out.println("Side A: " + a);
                    System.out.println("Side B: " + b);
                    System.out.println("Hypotenuse: " + c);
                    System.out.println("Angle A: " + angleA);
                    System.out.println("Angle B: " + angleB);
                    System.out.println("Angle C: 90");
                    System.out.println("Area: " + area);
                }
            } else {
                System.out.println("Invalid choice.");
            }
        } 
        // PROBLEM 4: TRIGONOMETRIC IDENTITY VERIFIER
        else if (problemChoice == 4) {
            System.out.println("Trigonometric Identity Verifier");
            System.out.print("Enter angle in degrees: ");
            double angle = input.nextDouble();
            double radians = Math.toRadians(angle);
            double tolerance = 0.000001;
            double sin = Math.sin(radians);
            double cos = Math.cos(radians);
            double tan = Math.tan(radians);
            
            // Identity 1: sin^2 + cos^2 = 1
            double left1 = Math.pow(sin, 2) + Math.pow(cos, 2);
            System.out.println("\nIdentity 1: sin^2(θ) + cos^2(θ) = 1");
            System.out.println("Left side: " + left1 + " | Right side: 1.0");
            System.out.println(Math.abs(left1 - 1.0) <= tolerance ? "Result: Valid" : "Result: Invalid");

            // Identity 2: 1 + tan^2 = sec^2
            System.out.println("\nIdentity 2: 1 + tan^2(θ) = sec^2(θ)");
            if (Math.abs(cos) < tolerance) {
                System.out.println("Cannot verify (secant is undefined).");
            } else {
                double sec = 1 / cos;
                double left2 = 1 + Math.pow(tan, 2);
                double right2 = Math.pow(sec, 2);
                System.out.println("Left side: " + left2 + " | Right side: " + right2);
                System.out.println(Math.abs(left2 - right2) <= tolerance ? "Result: Valid" : "Result: Invalid");
            }

            // Identity 3: sin(2θ) = 2*sin(θ)*cos(θ)
            double left3 = Math.sin(2 * radians);
            double right3 = 2 * sin * cos;
            System.out.println("\nIdentity 3: sin(2θ) = 2*sin(θ)*cos(θ)");
            System.out.println("Left side: " + left3 + " | Right side: " + right3);
            System.out.println(Math.abs(left3 - right3) <= tolerance ? "Result: Valid" : "Result: Invalid");
        } 
        // PROBLEM 5: WAVE PROPERTIES ANALYZER
        else if (problemChoice == 5) {
            System.out.println("Wave Properties Analyzer");
            System.out.print("Enter amplitude: ");
            double amplitude = input.nextDouble();

            System.out.print("Enter frequency: ");
            double frequency = input.nextDouble();

            System.out.print("Enter phase shift (degrees): ");
            double phaseShift = input.nextDouble();

            System.out.print("Enter time: ");
            double time = input.nextDouble();

            if (amplitude < 0 || frequency <= 0 || Double.isNaN(time) || Double.isNaN(phaseShift)) {
                System.out.println("Invalid input parameters.");
            } else {
                double phaseRadians = Math.toRadians(phaseShift);
                double angle = frequency * time + phaseRadians;
                double waveValue = amplitude * Math.sin(angle);
                double tolerance = 0.000001;

                System.out.println("\nWave value: " + waveValue);

                if (Math.abs(waveValue - amplitude) <= tolerance) {
                    System.out.println("Position: At Peak");
                } else if (Math.abs(waveValue + amplitude) <= tolerance) {
                    System.out.println("Position: At Trough");
                } else if (Math.abs(waveValue) <= tolerance) {
                    System.out.println("Position: Zero-Crossing");
                } else {
                    System.out.println("Position: Between extrema");
                }

                // Calculate its next peak
                double peakAngle = Math.PI / 2;
                double currentCycle = (angle - peakAngle) / (2 * Math.PI);
                double nextCycle = Math.ceil(currentCycle);
                double nextPeakTime = ((peakAngle + (2 * Math.PI * nextCycle)) - phaseRadians) / frequency;
                if (nextPeakTime <= time + tolerance) {
                    nextCycle++;
                    nextPeakTime = ((peakAngle + (2 * Math.PI * nextCycle)) - phaseRadians) / frequency;
                }
                System.out.println("Next peak time: " + nextPeakTime);
                System.out.println("\nWave Visualization:");

                int width = 60;
                int height = 15;

                for (int row = 0; row < height; row++) {
                    double yLevel = amplitude - (2 * amplitude * row / (height - 1));
                    for (int column = 0; column < width; column++) {
                        double displayTime = time + (column - width / 2) * 0.1;
                        double displayAngle = frequency * displayTime + phaseRadians;
                        double displayValue = amplitude * Math.sin(displayAngle);

                        if (column == width / 2 && Math.abs(displayValue - yLevel) < amplitude / 10) {
                            System.out.print("X");
                        } else if (Math.abs(displayValue - yLevel) < amplitude / 12) {
                            System.out.print("*");
                        } else if (Math.abs(yLevel) < amplitude / 20) {
                            System.out.print("-");
                        } else {
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
            }
        } else {
            System.out.println("Invalid selection.");
        }
        input.close();
    }
}