package Aula10_HashSet;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Exerc7_LetrasDoAlfabeto {

    public static void main(String[] args) {

        Set<String> alfabeto = new HashSet<>();

          Scanner sc = new Scanner(System.in);
       

        System.out.println("Digite o Alfabeto. ");

        for (int i = 1; i < 27; i++) {
            System.out.println("Digite o " + i + " Alfabeto :");
            alfabeto.add(sc.nextLine());

        }
        
       System.out.println("Tamanho do Alfabeto: " + alfabeto.size());
        

    }
    
    

}
