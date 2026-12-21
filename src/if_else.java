import java.util.Scanner;

public class if_else {

    public static void execute() {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o seu nome:");
        String name = input.nextLine();

        System.out.println("Digite sua idade:");
        int age = input.nextInt();

        System.out.println("\nOlá, " + name);

        if (age >= 18){
            System.out.println("Você pode dirigir.");
        } else {
            System.out.println("Voce não pode dirigir");
        }
    }
}
