package SMA;

import java.util.LinkedHashMap;
import java.util.Map;

public class AnalizadorEntrada {
    private final Map<String, String> parametros;

    public AnalizadorEntrada(String entradaCruda) {
        this.parametros = new LinkedHashMap<>();
        if (entradaCruda != null && !entradaCruda.trim().isEmpty()) {
            String[] pares = entradaCruda.split("[;|]");
            for (String par : pares) {
                String[] kv = par.split("=");
                if (kv.length == 2) {
                    parametros.put(kv[0].trim().toLowerCase(), kv[1].trim());
                }
            }
        }
    }

    public boolean contieneClave(String clave) {
        return parametros.containsKey(clave.toLowerCase());
    }

    public String obtenerValor(String clave) {
        return parametros.get(clave.toLowerCase());
    }

    public double[] obtenerVector(String clave) {
        String raw = obtenerValor(clave);
        String[] partes = raw.split(",");
        double[] vector = new double[partes.length];
        for (int i = 0; i < partes.length; i++) {
            vector[i] = Double.parseDouble(partes[i].trim());
        }
        return vector;
    }

    public Map<String, String> getMapa() {
        return parametros;
    }
}