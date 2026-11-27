package SMA;

public class MotorPredictivo {

    public static String procesar(AnalizadorEntrada datos) {
        double[] vectorX = datos.obtenerVector("x");
        double[] vectorY = datos.obtenerVector("y");

        Sumatorias sum1 = new Sumatorias(vectorX, vectorY);
        Regresion reg = new Regresion();

        double b0 = reg.calcularBeta0(sum1);
        double b1 = reg.calcularBeta1(sum1);
        double r2 = reg.calcularRSquared(sum1, b0, b1);

        StringBuilder sb = new StringBuilder();
        sb.append("ENFOQUE EJECUTADO: Regresion Lineal Simple (SLR)\n");
        sb.append(String.format("Ecuacion ajustada: Y = %.4f + (%.4f) * X\n", b0, b1));
        sb.append(String.format("Coeficiente R^2: %.4f (Ajuste del %.2f%%)\n", r2, r2 * 100));
        sb.append("-------------------------------------------------------\n");
        sb.append("5 Predicciones:\n");

        double ultimoX = vectorX[vectorX.length - 1];
        for (int i = 1; i <= 5; i++) {
            double xPrueba = ultimoX + i;
            double prediccion = reg.predict(xPrueba, b0, b1);
            sb.append(String.format("  %d) Para X = %.2f  -->  Y Estimada = %.4f\n", i, xPrueba, prediccion));
        }

        return sb.toString();
    }
}