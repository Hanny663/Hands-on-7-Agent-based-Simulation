package SMA;

import java.util.Random;

public class HitAndMiss {

    public double calcular(AnalizadorEntrada datos) {
        double limite = Double.parseDouble(datos.obtenerValor("limite"));
        double maximo = Double.parseDouble(datos.obtenerValor("maximo"));
        int simulaciones = Integer.parseInt(datos.obtenerValor("n"));

        Random random = new Random();
        int fallas = 0;

        for (int i = 0; i < simulaciones; i++) {
            double valorSimulado = random.nextDouble() * maximo;
            if (valorSimulado > limite) {
                fallas++;
            }
        }

        return (double) fallas / simulaciones * 100;
    }
}