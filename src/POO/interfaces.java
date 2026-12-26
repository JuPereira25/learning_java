package POO;

public class interfaces {
    interface swimmer{
        void swin();
    }

    interface runner{
        void run();
    }
    public static class People implements swimmer, runner {
        public void swin() {
            System.out.println("swimming. . .");
        }

        public void run() {
            System.out.println("running ...");
        }
    }
}
