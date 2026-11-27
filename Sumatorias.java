package SMA;

public class Sumatorias {

    double[] x = {108, 115, 106, 97, 95, 91, 97, 83, 83, 78, 54, 67, 56,
                  53, 61, 115, 81, 78, 30, 45, 99, 32, 25, 28, 90, 89};

    double[] y = {95, 96, 95, 97, 93, 94, 95, 93, 92, 86, 73, 80, 65, 69,
                  77, 96, 87, 89, 60, 63, 95, 61, 55, 56, 94, 93};

    public Sumatorias() {
    }

    public Sumatorias(double[] x, double[] y) {
        this.x = x;
        this.y = y;
    }

    public int cantidadX() {
        return x.length;
    }

    public double sumarX() {
        double suma = 0;
        for (double valor : x) {
            suma += valor;
        }
        return suma;
    }

    public double sumarY() {
        double suma = 0;
        for (double valor : y) {
            suma += valor;
        }
        return suma;
    }

    public double[] XCuadrada() {
        double[] resultado = new double[x.length];
        for (int i = 0; i < x.length; i++) {
            resultado[i] = x[i] * x[i];
        }
        return resultado;
    }

    public double sumarXCuadrada() {
        double sumaTotal = 0;
        for (double valor : x) {
            sumaTotal += (valor * valor);
        }
        return sumaTotal;
    }

    public double sumarXPorY() {
        double sumaTotal = 0;
        for (int i = 0; i < x.length; i++) {
            sumaTotal += (x[i] * y[i]);
        }
        return sumaTotal;
    }
}