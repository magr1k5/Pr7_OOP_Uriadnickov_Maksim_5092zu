import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Создаем игровой движок
        GameEngine engine = new GameEngine();

        // Создаем контроллеры
        KeyboardController keyboard = new KeyboardController();
        GamepadController gamepad = new GamepadController();
        VRController vr = new VRController();

        // Подключаем контроллеры
        engine.addObserver(keyboard);
        engine.addObserver(gamepad);
        engine.addObserver(vr);

        // Проверяем обработку неподдерживаемого контроллера
        GameObserver unsupported = new GameObserver() {
            @Override
            public void update(String event) {
                System.out.println("Неизвестный контроллер: " + event);
            }
        };

        try {
            engine.addObserver(unsupported);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Запускаем игру
        engine.startGame();

        // Выбираем тип игры
        System.out.println("\nВыберите тип игры:");
        System.out.println("1. Экшен");
        System.out.println("2. Гонки");
        System.out.println("3. Приключение");
        System.out.print("Ваш выбор: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                engine.setGameType(GameType.ACTION);
                break;
            case "2":
                engine.setGameType(GameType.RACING);
                break;
            case "3":
                engine.setGameType(GameType.ADVENTURE);
                break;
            default:
                System.out.println("Неверный выбор. Выбран режим ACTION.");
                engine.setGameType(GameType.ACTION);
        }

        // Получаем ввод с клавиатуры
        System.out.println("\n--- Ввод с клавиатуры ---");
        ControllerInput keyboardInput = new KeyboardAdapter("W");
        engine.processInput(keyboardInput);

        // Получаем ввод с геймпада
        System.out.println("\n--- Ввод с геймпада ---");
        ControllerInput gamepadInput =
                new GamepadAdapter("LEFT_STICK_UP");
        engine.processInput(gamepadInput);

        // Получаем ввод с VR-контроллера
        System.out.println("\n--- Ввод с VR-контроллера ---");
        ControllerInput vrInput = new VRAdapter("JUMP");
        engine.processInput(vrInput);

        System.out.println("\n--- Взаимодействие в выбранном режиме ---");
        engine.processInput(new KeyboardAdapter("E"));

        // Проверяем обработку неправильного сигнала
        System.out.println("\n--- Проверка ошибки адаптера ---");

        try {
            ControllerInput wrongInput = new KeyboardAdapter("Q");
            engine.processInput(wrongInput);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
        }

        // Отключаем VR-контроллер во время работы
        System.out.println("\n--- Отключение VR-контроллера ---");
        engine.removeObserver(vr);

        // Отправляем событие паузы
        engine.pauseGame();

        engine.endGame();

        scanner.close();
    }
}