package POO;

public class enumConstructor {
    enum Level {
        LOW("Low level"),
        MEDIUM("Medium level"),
        HIGH("High level");

        private String description;

        private Level(String description){
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }
}
