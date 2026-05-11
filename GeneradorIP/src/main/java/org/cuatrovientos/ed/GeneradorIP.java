package org.cuatrovientos.ed;

import java.util.Random;

public class GeneradorIP {

    private Random random = new Random();
    public int GenerarNumero(int min, int max) {
        return random.nextInt((max - min) + 1) + min;
    }
    public String GenerarIp() {
        int octeto1 = GenerarNumero(1, 254);
        int octeto2 = GenerarNumero(0, 254);
        int octeto3 = GenerarNumero(0, 254);
        int octeto4 = GenerarNumero(1, 254);

        return octeto1 + "." + octeto2 + "." + octeto3 + "." + octeto4;
    }
}
