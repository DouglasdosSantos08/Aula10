package Aula10_HashSet;

import java.util.HashSet;
import java.util.Set;

public class Exemplo_Hashset {

    public static void main(String[] args) {
        Set<String> frutas = new HashSet<>();

        frutas.add("Maça");
        frutas.add("banana");
        frutas.add("Laranja");
        frutas.add("Maça"); //adicionando um elemento duplicado
        System.out.println(frutas); // Laranja, Maça, Banana [ordem não garantida]
        
        for(String fruta : frutas) {
            System.out.println(fruta);
        }
        
        //verificando se um elemento existe
        if(frutas.contains("banana")) {
            System.out.println("Banana Encontrada");
        }else{
            System.out.println("Banana Não Encontrada");
        }
        

    }

}
