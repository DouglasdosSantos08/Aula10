
package Aula10_HashSet;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Exemplo2_HashSet_Interativo {
    
    public static void main(String[] args) {
        
        Set<String> frutas = new HashSet<>();
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Quantas Frutas você deseja Adicionar? ");   
        
        int quantidade = teclado.nextInt();
        teclado.nextLine();
        
        
        for (int i = 1; i <= quantidade; i++) {
            System.out.println("Digite o nome da fruta "+i+" :"); 
            String fruta = teclado.nextLine();
            boolean adicionada = frutas.add(fruta);
            if(!adicionada) {
                System.out.println("A Fruta "+fruta+ " Já foi adicionada e será ignorada");
                
                
                
                
            }
            
            
            
            
        }
        
        System.out.println("Frutas Adicionadas (sem Duplicadas");
        for(String fruta : frutas){
            System.out.println(fruta);
        }
        
        //Pesquisar uma fruta
        System.out.println("Digite uma fruta para verificar se ela está na lista: ");
        String busca = teclado.nextLine();  
        if (frutas.contains(busca)) {
            System.out.println (busca + " encontrada");
            
            
        }else{
            System.out.println(busca + " Não está na Lista");
            
            
        }
        
        
    }
    
}
