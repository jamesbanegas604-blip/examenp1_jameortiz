/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examp1_jamesrtiz;
import java.util.Scanner;
/**
 *
 * @author james
 */
public class Examp1_jamesrtiz {
 static Scanner sc = new Scanner (System.in);
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int op = menu();
        while (op!=4){
            switch (op){
                case 1:
                    ejercicio1();
                    break;
                case 2:
                    sc.nextLine();
                    System.out.println("ingrese la cadena principal");
                    String cadeprin = sc.nextLine();
                    System.out.println("ingrese la cadena a buscar");
                    String cadebus = sc.next();
                    cadeprin = cadeprin.toLowerCase();
                    cadebus = cadebus.toLowerCase();
                    int r =  ejercicio2(cadeprin,cadebus);
                    if (r==1){
                        System.out.println("La cadena principa; si con tiene la subcadena");
                    }else{
                        System.out.println("la cadena principal no contiene la subcadena");
                    }
                    break;
                case 3 :
                    ejercicio3();
                    break;
                case 4 :
                    System.out.println("cheque bro ");
                
                default:
                    System.out.println("opcion invalida brother");
            }
            op=menu();
            
        }
        // TODO code application logic here
    }
    public static int menu(){
        System.out.println("---MENU---");
        System.out.println("1. conversion binaria a decimal");
        System.out.println("2. contains manual");
        System.out.println("3. remplaz de palabra ");
        int op = sc.nextInt();
        while (op<1||op>4){
            System.out.println("opcion invalida");
            System.out.println("---MENU---");
            System.out.println("1. conversion binaria a decimal");
            System.out.println("2. contains manual");
            System.out.println("3. remplaz de palabra ");
            op = sc.nextInt();
            
        }
        return op;
    }
    public static void ejercicio1(){
        String num = "";
        int i =0;
        while (num.length()<8){
            char bina = ' ';
            System.out.println("ingrse un numero");
            bina = sc.next().charAt(0) ;
            while (bina!= '0' && bina!= '1'){
                System.out.println("debe ser 1 o 0");
                bina = sc.next().charAt(0);
            }
            num+=bina;
          
            
        }
         System.out.println(num);
        i=num.length()-1;
        int potencia = 0;
       
        int decim=0;
        while (i>=0){
           
            if (num.charAt(i)=='1'){
                
                 decim+=Math.pow(2,potencia);
                
            }
            potencia++;
            i--;
        }
        System.out.println("binario: "+ num +" ---> decimal: "+decim);
        
    }
    
    public static void ejercicio3(){
        
        String cadena,acumulador, buscar, remplazar;
        sc.nextLine();
         System.out.println("ingrese una cadena");
         cadena=sc.nextLine();
         cadena = cadena.toLowerCase();
         System.out.println("Ingrese palabra a buscar ");
         buscar =sc.next();
         System.out.println("ingrese la palabra de remplazo ");
         remplazar=sc.next();
         for (int i = 0;i<= cadena.length()-buscar.length();i++ ){
            int rest = 0;
            for (int j = 0; j< buscar.length();j++){
                if (cadena.charAt(i+j) ==buscar.charAt(j) ){
                  rest++;  
                }
            }
            if (rest == buscar.length()){
            String antes =" ";
            String despue =" ";
            for (int k = 0; k < i ;k++   ){
                antes+=cadena.charAt(k);
            }
            for (int k = i+buscar.length();k<cadena.length();k++){
                despue+=cadena.charAt(k);
            }
                System.out.println(antes+remplazar+despue);
            } 
             
        }
          System.out.println("la palabra "+buscar+"no fue encontrada en la cadena");

         
         
        
    }
    public static int ejercicio2(String x , String y){
        
        for (int i = 0;i<= x.length()-y.length();i++ ){
            int rest = 0;
            for (int j = 0; j< y.length();j++){
                if (x.charAt(i+j) ==y.charAt(j) ){
                  rest++;  
                }
            }
            if (rest == y.length()){
                return 1;
            } 
             
        }
      
        return 0;
    }
    
     
    
    
}

