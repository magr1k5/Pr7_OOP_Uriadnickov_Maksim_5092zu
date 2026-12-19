public class KeyboardAdapter implements ControllerInput {

    private final String key;

    public KeyboardAdapter(String key) {
        this.key = key;
    }

    @Override
    public String getInput() {
        switch (key.toUpperCase()) {
            case "W":
                return "Движение вперёд";
            case "S":
                return "Движение назад";
            case "A":
                return "Движение влево";
            case "D":
                return "Движение вправо";
            case "SPACE":
                return "Прыжок";
            case "E":
                return "Взаимодействие";
            default:
                throw new IllegalArgumentException(
                        "Неизвестная клавиша: " + key
                );
        }
    }
}