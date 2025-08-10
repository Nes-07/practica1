/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package co.unicauca.figures.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author YEIMY
 */
public class testTriangle {
    public testTriangle() {
    }
    @Test
    public void testPerimeter() {
        System.out.println("calculate Perimeter");
        Triangle triangle = new Triangle(3, 4, 5);
        double expResult = 3 + 4 + 5; 
        double result = triangle.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }

    @Test
    public void testArea() {
        System.out.println("calculate Area");
        Triangle triangle = new Triangle(3, 4, 5);
        // Fórmula de Herón para 3-4-5
        double s = (3 + 4 + 5) / 2.0; 
        double expResult = Math.sqrt(s * (s - 3) * (s - 4) * (s - 5)); 
        double result = triangle.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
}
