import java.util.ArrayList;
import java.util.List;

public class GameEngine {

    private GameType gameType = GameType.ACTION;
    private final List<GameObserver> observers = new ArrayList<>();

    public void addObserver(GameObserver observer) {
        if (observer == null) {
            throw new IllegalArgumentException("Контроллер не может быть null!");
        }

        if (!(observer instanceof KeyboardController)
                && !(observer instanceof GamepadController)
                && !(observer instanceof VRController)) {
            throw new IllegalArgumentException("Неподдерживаемый контроллер!");
        }

        if (observers.contains(observer)) {
            throw new IllegalArgumentException("Контроллер уже подключен!");
        }

        observers.add(observer);
        System.out.println("Контроллер подключен: "
                + observer.getClass().getSimpleName());
    }

    public void removeObserver(GameObserver observer) {
        if (!observers.remove(observer)) {
            System.out.println("Контроллер не подключен.");
            return;
        }

        System.out.println("Контроллер отключен.");
    }
    private void notifyObservers(String event) {
        for (GameObserver observer : observers) {
            observer.update(event);
        }
    }
    public void startGame() {
        System.out.println("Игра началась!");
        notifyObservers("Начало игры");
    }


    public void pauseGame() {
        System.out.println("Игра приостановлена!");
        notifyObservers("Пауза");
    }


    public void endGame() {
        System.out.println("Игра завершена!");
        notifyObservers("Конец игры");
    }


    public void setGameType(GameType gameType) {
        if (gameType == null) {
            throw new IllegalArgumentException("Тип игры не может быть null!");
        }

        this.gameType = gameType;
        System.out.println("Выбран режим игры: " + gameType);
    }


    public void processInput(ControllerInput input) {
        if (input == null) {
            throw new IllegalArgumentException("Ввод не может быть null!");
        }

        String command = input.getInput();

        switch (gameType) {
            case ACTION:
                if (command.equals("Движение вперёд")
                        || command.equals("Движение назад")
                        || command.equals("Движение влево")
                        || command.equals("Движение вправо")
                        || command.equals("Прыжок")) {
                    System.out.println("Экшен: выполнена команда — " + command);
                } else {
                    System.out.println("Эта команда недоступна в режиме ACTION.");
                }
                break;

            case RACING:
                if (command.equals("Движение вперёд")
                        || command.equals("Движение назад")
                        || command.equals("Движение влево")
                        || command.equals("Движение вправо")) {
                    System.out.println("Гонки: выполнена команда — " + command);
                } else {
                    System.out.println("Эта команда недоступна в режиме RACING.");
                }
                break;

            case ADVENTURE:
                if (command.equals("Движение вперёд")
                        || command.equals("Движение назад")
                        || command.equals("Движение влево")
                        || command.equals("Движение вправо")
                        || command.equals("Прыжок")
                        || command.equals("Взаимодействие")) {
                    System.out.println("Приключение: выполнена команда — " + command);
                } else {
                    System.out.println("Эта команда недоступна в режиме ADVENTURE.");
                }
                break;
        }
    }
}
