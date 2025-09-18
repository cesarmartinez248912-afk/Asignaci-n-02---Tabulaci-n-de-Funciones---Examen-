package pruebatabula;

import java.util.function.DoubleUnaryOperator;

public class Tabula {


    public void tabula(DoubleUnaryOperator f, double xi, double xf, int incx) {
        if (incx <= 0) {
            System.out.println("El incremento debe ser mayor que cero.");
            return;
        }

        double x = xi;
        double maxY = Double.NEGATIVE_INFINITY;
        double minY = Double.POSITIVE_INFINITY;
        double xMax = xi;
        double xMin = xi;

        System.out.println("x\t\tf(x)");
        System.out.println("----------------------");

        while (x <= xf) {
            double y = f.applyAsDouble(x);
            System.out.printf("%.4f\t%.4f%n", x, y);
            if (y > maxY) {
                maxY = y;
                xMax = x;
            }
            if (y < minY) {
                minY = y;
                xMin = x;
            }
            x += incx;
        }
        System.out.println("\nPunto máximo: x = " + xMax + ", f(x) = " + maxY);
        System.out.println("Punto mínimo: x = " + xMin + ", f(x) = " + minY);
    }
}