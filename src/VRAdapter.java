public class VRAdapter implements ControllerInput {

    private final String gesture;

    public VRAdapter(String gesture) {
        this.gesture = gesture;
    }

    @Override
    public String getInput() {
        switch (gesture.toUpperCase()) {
            case "MOVE_FORWARD":
                return "Движение вперёд";
            case "MOVE_BACKWARD":
                return "Движение назад";
            case "MOVE_LEFT":
                return "Движение влево";
            case "MOVE_RIGHT":
                return "Движение вправо";
            case "JUMP":
                return "Прыжок";
            case "INTERACT":
                return "Взаимодействие";
            default:
                throw new IllegalArgumentException(
                        "Неизвестный жест VR: " + gesture
                );
        }
    }
}