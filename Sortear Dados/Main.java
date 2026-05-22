package Senai_LPP_Dados;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Insira a quantidade de dados:");
        int n;
        
        n = entrada.nextInt();
        
        for(int i = 0; i < n; i++){

            int dados = (int)(Math.random()* 6) + 1;
            System.out.println("Dado " + (i+1) + ":");
            switch(dados){
                case 1:
                    System.out.println("┌─────┐");
                    System.out.println("│     │");
                    System.out.println("│  *  │");
                    System.out.println("│     │");
                    System.out.println("└─────┘");
                    break;

                  case 2:
                    System.out.println("┌─────┐");
                    System.out.println("│ *   │");
                    System.out.println("│     │");
                    System.out.println("│   * │");
                    System.out.println("└─────┘");
                    break;

                  case 3:
                    System.out.println("┌─────┐");
                    System.out.println("│ *   │");
                    System.out.println("│  *  │");
                    System.out.println("│   * │");
                    System.out.println("└─────┘");
                    break;
                    
                
                case 4:
                    System.out.println("┌─────┐");
                    System.out.println("│ * * │");
                    System.out.println("│     │");
                    System.out.println("│ * * │");
                    System.out.println("└─────┘");
                    break;

                 case 5:
                    System.out.println("┌─────┐");
                    System.out.println("│ * * │");
                    System.out.println("│  *  │");
                    System.out.println("│ * * │");
                    System.out.println("└─────┘");
                    break;

                 case 6:
                    System.out.println("┌─────┐");
                    System.out.println("│ * * │");
                    System.out.println("│ * * │");
                    System.out.println("│ * * │");
                    System.out.println("└─────┘");
                    break;

            }
        }
    }    
}
