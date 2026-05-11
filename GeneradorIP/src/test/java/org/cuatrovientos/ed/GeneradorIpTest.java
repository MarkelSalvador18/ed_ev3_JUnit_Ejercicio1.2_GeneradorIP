package org.cuatrovientos.ed;

public class GeneradorIpTest {

    private GeneradorIP generador = new GeneradorIP();

    public void testGenerarNumero() {

        for (int i = 0; i < 1000; i++) {

            int numero = generador.GenerarNumero(0, 254);

            if (numero >= 0 && numero <= 254) {
            	System.out.println("Error");
            }
        }
    }

	public void testGeneraIp() {
		
        String ip = generador.GenerarIp();

        String[] partes = ip.split("\\.");

        if (partes[0].equals("0")) {
            return;
        }

        if (partes[3].equals("0")) {
            return;
        }
}
}
