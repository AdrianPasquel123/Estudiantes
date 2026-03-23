package ec.edu.espoch.nuevaclasse;

public class Nuevaclasse {

    public static void main(String[] args) {
        
        /*byte numeroUNO=9;
        byte numeroDOS=8;
        
        if(numeroUNO>=0 && numeroDOS<=10){
            if(numeroDOS>=0 && numeroUNO<=10){
                if(numeroUNO>numeroDOS){
                    System.out.println("El numero mayor es:"+numeroUNO);
                }else{
                    System.out.println("El nuemero mayor es;"+numeroDOS);
                }
            }
        }*/
        /*int opcion=3;
        
        int numerUNO=5;
        int numerDOS=10;
        int resultado=0;
        switch (opcion) {
            case 1:
                resultado=numerUNO+numerDOS;
                System.out.println("Resultado:"+resultado);
                break;
            case 2:
                resultado=numerUNO-numerDOS;
                System.out.println("Resultado:"+resultado);
                break;
            case 3:
                resultado=numerUNO*numerDOS;
                System.out.println("Resultado:"+resultado);
                break;
            case 4:
                if(numerUNO>0 && numerDOS>0){
                    resultado=numerUNO/numerDOS;
                    System.out.println("Resultado division:"+resultado);;
                    
                }
                break;
            default:
                throw new AssertionError();
        } *//*
        int multi=20;
        for (int i=0; i<5; i++){
        
            System.out.println(multi+" x "+i+"="+(multi*i));
        
        
        */
        int multi=20;
        int cont=1;
        /*while (cont<5) {            
            //se va a repetir
            cont=cont+1;
            System.out.println(multi +" x "+cont+"="+(multi*cont));
        }*/
         do {            
            System.out.println(multi +" x "+cont+"="+(multi*cont));
            cont=cont+1;
        } while (cont<1);
    }
}



