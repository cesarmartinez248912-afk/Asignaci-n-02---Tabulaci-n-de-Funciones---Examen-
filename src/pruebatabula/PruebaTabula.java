
package pruebatabula;

import java.util.function.DoubleUnaryOperator;

public class PruebaTabula {

    public static void main(String[] args) {
        Tabula t = new Tabula();       
        DoubleUnaryOperator f = x -> 4 * Math.pow(x, 3) - 6 * Math.pow(x, 2) + 3;       
        DoubleUnaryOperator g = x -> Math.pow(x, 2) - Math.sqrt(Math.abs(Math.cos(x)));   
        System.out.println("=== Tabulación de f(x) = 4x³ - 6x² + 3 ===");
        t.tabula(f, 0.0, 2.0, (int) 1); 
        System.out.println("\n=== Tabulación de g(x) = x² - √(cos(x)) ===");
        t.tabula(g, 0.0, 6.0, (int) 1);
    }
    
}
