
package Aula10_HashSet;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;


public class Exerc8_NomeAnimais {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Set<String> animal = new HashSet<>();
        
         System.out.println("Digite os Animais. ");

        for (int i = 1; i < 6; i++) {
            System.out.println("Digite o " + i + " Animal :");
            animal.add(sc.nextLine());

        }
        
       for(String animais : animal){
            System.out.println(animais);
            
        }  
        
        
    }

    
}
