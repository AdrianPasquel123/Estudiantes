package ec.edu.espoch.clasetres;

import java.util.Scanner;

public class ClaseTres {

    public static void main(String[] args) {

        
        Scanner entrada= new Scanner(System.in);
        // declarar
        int[]notas=new int[4];
        
        for(int i=0; i<notas.length; i++){
            notas[i]=entrada.nextInt();
            System.out.println("valor"+notas[i]);
        }
        for(int i=0; i<notas.length; i++){
            System.out.println("valor"+i+":"+notas[i]);
        }
        
        
    }
}
