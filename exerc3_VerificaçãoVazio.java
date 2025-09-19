package Aula10_HashSet;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class exerc3_VerificaçãoVazio {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Set<Integer> numeros = new HashSet<>();

        System.out.println("Digite 5 números. ");

        for (int i = 1; i < 6; i++) {
            System.out.println("Digite o " + i + " Número :");
            numeros.add(sc.nextInt());

        }
        System.out.println("Números Antes de Limpar " + numeros);
        numeros.clear();
        System.out.println(numeros);
        
        
        
        
    }

}
