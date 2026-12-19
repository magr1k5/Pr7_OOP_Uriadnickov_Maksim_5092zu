public class VRController implements GameObserver {

    @Override
    public void update(String event) {
        System.out.println("VR-контроллер получил событие: " + event);

        if (event.equals("Начало игры")) {
            System.out.println("VR-джойстик активирован.");
        } else if (event.equals("Пауза")) {
            System.out.println("VR-управление приостановлено.");
        } else if (event.equals("Конец игры")) {
            System.out.println("VR-джойстик деактивирован.");
        }
    }
}