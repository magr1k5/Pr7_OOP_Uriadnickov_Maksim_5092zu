public class GamepadController implements GameObserver {

    @Override
    public void update(String event) {
        System.out.println("Геймпад получил событие: " + event);

        if (event.equals("Начало игры")) {
            System.out.println("Геймпад готов к управлению.");
        } else if (event.equals("Пауза")) {
            System.out.println("Геймпад приостановил управление.");
        } else if (event.equals("Конец игры")) {
            System.out.println("Геймпад отключил управление.");
        }
    }
}