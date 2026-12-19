public class GamepadAdapter implements ControllerInput {

    private final String signal;

    public GamepadAdapter(String signal) {
        this.signal = signal;
    }

    @Override
    public String getInput() {
        switch (signal.toUpperCase()) {
            case "LEFT_STICK_UP":
                return "Движение вперёд";
            case "LEFT_STICK_DOWN":
                return "Движение назад";
            case "LEFT_STICK_LEFT":
                return "Движение влево";
            case "LEFT_STICK_RIGHT":
                return "Движение вправо";
            case "A_BUTTON":
                return "Прыжок";
            case "X_BUTTON":
                return "Взаимодействие";
            default:
                throw new IllegalArgumentException(
                        "Неизвестный сигнал геймпада: " + signal
                );
        }
    }
}