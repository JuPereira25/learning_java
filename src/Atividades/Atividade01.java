package Atividades;
import java.util.Scanner;

public class Atividade01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String operacao = scanner.nextLine().trim();
        boolean operacaoValida = false;

        switch (operacao) {
            case "DEPOSITO":
            case "SAQUE":
            case "TRANSFERENCIA":
                operacaoValida = true;
                break;
        }

        System.out.println(operacaoValida ? "VALID" : "INVALID");

        scanner.close();
    }
}
