
package Aula10_HashSet;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;


public class Exerc5_AdicioneCores {
    
    public static void main(String[] args) {
        
      Scanner sc = new Scanner(System.in);
        Set<String> cores = new HashSet<>();

        System.out.println("Digite 5 Nome de Cores. ");

        for (int i = 1; i < 6; i++) {
            System.out.println("Digite a " + i + " Cor :");
            cores.add(sc.nextLine());

        }    
        
        
          ArrayList<String> cor = new ArrayList<>(cores);
        
        
        System.out.println("ArrayList Convertida: "+cor);
        
        
    }
    
}
