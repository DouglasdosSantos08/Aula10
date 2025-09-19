
package Aula10_HashSet;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;


public class Exerc1_HashSet_AdicNum {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        Set<Integer> num = new HashSet<>();   
        
        
          
        System.out.println("Digite 10 números. ");   
        
      
       
        
        
        for (int i = 0; i < 10; i++) {
            System.out.println("Digite o "+i+" Número :"); 
             num.add(sc.nextInt());
        
                
                
                
                
            }

        if (num.contains(5)) {
            System.out.println (5 + " encontrado");
            
        }else{
            System.out.println(5 + " Não Está na lista de Números");
        }   
         
        }
    
     
    
    
    }
    

