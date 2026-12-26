package POO;

public class javaSuper {
    public void animalSound() {
        System.out.println("The animal makes a sound");
    }
}

class Dog extends javaSuper {
    public void animalSound(){
        super.animalSound();
        System.out.println("The dog says: bow wow");
    }
}

