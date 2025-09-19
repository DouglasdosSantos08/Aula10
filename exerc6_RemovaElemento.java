
package Aula10_HashSet;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;


public class exerc6_RemovaElemento {
    
    public static void main(String[] args) {
        
  Scanner teclado = new Scanner(System.in);
        Set<String> cidades = new HashSet<>();   
  
        
       
 
       cidades.add("Rio de Janeiro");
        cidades.add("São Paulo");
        cidades.add("Belo Horizonte");
        cidades.add("Curitiba");
        cidades.add("Salvador");
  

 
 
        System.out.println("Cidades antes da remoção de São Paulo: " + cidades);

       
        cidades.remove("São Paulo");

        
        System.out.println("Cidades após a Remoção: " + cidades);
    }
}