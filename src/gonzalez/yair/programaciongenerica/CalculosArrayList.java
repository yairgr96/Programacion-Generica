package gonzalez.yair.programaciongenerica;

import java.util.ArrayList;
import java.util.Scanner;

public class CalculosArrayList {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        System.out.println("Introdusca un numero entero (0 para terminar)");
        int num = sc.nextInt();

        while (num != 0){
            numeros.add(num);
            num = sc.nextInt();
        }

        //SUMA
        int suma = 0;
        for (int n : numeros){
            suma+=n;
        }
        //MEDIA
        double media = (double) suma / numeros.size();

        //NUMERO SUPERIORES A LA MEDIA
        int superiores = 0;
        for (int n : numeros ){
            if (n > media) superiores++;
        }

        System.out.println("Suma: " +suma);
        System.out.println("Media: " + media);
        System.out.println("Superiores a la media: " + superiores);






    }
}
