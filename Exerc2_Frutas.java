
package Aula10_HashSet;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;


public class Exerc2_Frutas {
    
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        Set<String> frutas = new HashSet<>();   
        
          System.out.println("Digite 5 Frutas. ");   
        
      
       
        
        
        for (int i = 1; i < 6; i++) {
            System.out.println("Digite a "+i+" Fruta :"); 
             frutas.add(teclado.nextLine());
             
        
                
                
                
                
            }
        
        String remover;
        System.out.println("Qual fruta deseja remover");
        remover = teclado.nextLine();
        if (frutas.contains(remover)) {
          frutas.remove(remover);  
            System.out.println("As Frutas Restantes São "+frutas);
            
            
        }
            
        
        
        
    }
    
}
