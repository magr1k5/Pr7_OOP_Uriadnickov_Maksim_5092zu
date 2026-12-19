public class KeyboardController implements GameObserver {

    @Override
    public void update(String event) {
        System.out.println("Клавиатура получила событие: " + event);

        if (event.equals("Начало игры")) {
            System.out.println("Клавиатура готова к управлению персонажем.");
        } else if (event.equals("Пауза")) {
            System.out.println("Управление с клавиатуры приостановлено.");
        } else if (event.equals("Конец игры")) {
            System.out.println("Клавиатурное управление завершено.");
        }
    }
}