package context;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        //Scanner
        Scanner sc = new Scanner(System.in);

        int num = 0;

        //Ciclo
        while (num != 11) {

            System.out.println("\nTABLAS DE MULTIPLICAR");
            System.out.println("Digite un número");
            System.out.println("(1 al 10)");
            System.out.println("(11 para salir)");

            num = sc.nextInt();

            //Condicional
            if (num >= 1 && num <= 10) {
                System.out.println("\nTabla del " + num);

                for (int i = 0; i <= 10; i++) {
                    int multiplo = num * i;
                    System.out.println(
                            num + " x " + i + " = " + multiplo
                    );
                }
            } else if (num == 11) {
                System.out.println("Salir");
            } else {
                System.out.println("¡ERROR!");
                System.out.println(
                        "Ingrese un número entre 1 y 10"
                );
            }
        }

        //Cierre Scanner
        sc.close();
    }
}