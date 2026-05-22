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
                    break;
                case 3 :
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
            bina = sc.next().charAt(0);
            while (bina!= '0' && bina!= '1'){
                System.out.println("debe ser 1 o 0");
                bina = sc.next().charAt(0);
            }
            num+=bina;
          
            
        }
         System.out.println(num);
        i=num.length()-1;
        while (i>=0){
            System.out.print(num.charAt(i));
            i--;
        }
    }

    
}
