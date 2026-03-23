package ec.edu.espoch.practica;

import java.util.Scanner;

public class Practica {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int cont = 0;
        double pMax = 0.0;
        for (int i = 1; i < 6; i++) {
            System.out.println("Ingrese el peso:");
            double peso = leer.nextDouble();
            if (peso >= 50.0) {
                cont = cont + 1;
                if (peso > pMax) {
                    pMax = peso;

                }
            }

        }
        System.out.println("N. sacos:" + cont);
        System.out.println("Peso Maximo:" + pMax);
    }

}
