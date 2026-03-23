package ec.edu.espoch.miprimerprograma;

public class MiPrimerPrograma {

    public static void main(String[] args) {
        
        System.out.println("Numero de bits: " + Integer.SIZE);
        System.out.println("Numero de Bytes: " + Integer.BYTES);
        System.out.println("Valor maximo: " + Integer.MAX_VALUE);
        System.out.println("Valor minimo: " + Integer.MIN_VALUE);
        
        String numUno= "3";
        
        var numDos="3";
        
        float numTres=3.0f;
    
       String num1="0.0";
       float num2=0.1f;
       float suma=(Float.parseFloat(num1))+ num2;
        System.out.println("Total suma:"+ suma);
        
        int valor=Integer.parseInt(num1);
        
        byte val=Byte.parseByte(num1);
        
    }
}
