package Exercicio2;


import java.util.ArrayList;

public class CestaFrutas extends Thread {
    public void run() {
        ArrayList<String> frutas = new ArrayList<>();
        frutas.add("Maçã");
        frutas.add("Banana");
        frutas.add("Laranja");
        frutas.add("Uva");
        frutas.add("Manga");

        for (String fruta : frutas) {
            System.out.println(fruta);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
