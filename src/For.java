public class For {
    public static void execute() {
        // Declaração 1: Inicia a variável(executa uma vez)
        // Declaração 2: Define a condição para continuar repetindo
        // Declaração 3: Atualiza a variável após cada repetição

        int sum = 0;
        for (int i = 1; i <= 5; i++ ) {
            sum = sum + i;
        }
        System.out.println("Sum is " + sum);
    }
}
