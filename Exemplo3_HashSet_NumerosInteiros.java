package Aula10_HashSet;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Exemplo3_HashSet_NumerosInteiros {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Set<Integer> conjunto1 = new HashSet<>();
        Set<Integer> conjunto2 = new HashSet<>();

        
        System.out.println("Digite 5 números para o primeiro conjunto: ");
        for (int i = 0; i < 5; i++) {
            System.out.println("Número " +(i+1)+ " : ");
            conjunto1.add(sc.nextInt());

            
        }
          System.out.println("Digite 5 números para o segundo conjunto: ");
        for (int i = 0; i < 5; i++) {
            System.out.println("Número " +(i+1)+ " : ");
            conjunto2.add(sc.nextInt());
        
        
        }
        
        Set<Integer> intersecao = new HashSet<>(conjunto1);
        intersecao.retainAll(conjunto2);
        
        System.out.println("Valores Repetidos dos dois Conjuntos: "+intersecao);
        
        
        
        
        
        
        
    }

}
