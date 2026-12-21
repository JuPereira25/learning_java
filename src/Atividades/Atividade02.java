package Atividades;

import java.util.Scanner;

public class Atividade02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String codigoOperador = scanner.nextLine();
        String codigoEsperado = scanner.nextLine();

        if (codigoOperador.equals(codigoEsperado)) {
            System.out.println("ACESSO LIBERADO");
        } else {
            System.out.println("ACESSO NEGADO");
        }

        scanner.close();
    }
}

