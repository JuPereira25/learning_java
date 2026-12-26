package POO;

public class abstraction {

    // Classe abstrata precisa ser public static para ser herdada fora daqui
    public abstract static class Animal {
        public abstract void animalSound();

        public void sleep() {
            System.out.println("Zzz");
        }
    }

    // Subclasse herdando de Animal (e não de abstraction)
    public static class Pig extends Animal {
        @Override
        public void animalSound() {
            System.out.println("The pig says: wee wee");
        }
    }
}
