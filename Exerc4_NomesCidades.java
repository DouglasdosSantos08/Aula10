
package Aula10_HashSet;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;


public class Exerc4_NomesCidades {
    
    public static void main(String[] args) {
        
       
        Scanner sc = new Scanner(System.in);
        Set<String> cidade = new HashSet<>();

        System.out.println("Digite 5 Nomes de Cidades. ");

        for (int i = 1; i < 6; i++) {
            System.out.println("Digite a " + i + " Cidade :");
            cidade.add(sc.nextLine());

        }
       
        System.out.println(cidade);
        
    }

}