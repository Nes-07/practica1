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
public class testSquare {
    public testSquare() {

    }
    @Test
    public void testPerimeterSquare() {
        System.out.println("calculate Perimeter (Square)");
        Square square = new Square(2);
        double expResult = 8.0; // 2+2+2+2
        double result = square.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }

    @Test
    public void testAreaSquare() {
        System.out.println("calculate Area (Square)");
        Square square = new Square(2);
        double expResult = 4.0; // 2 * 2
        double result = square.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
}
