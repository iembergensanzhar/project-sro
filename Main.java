public class Main {
    public static void main(String[] args) {
        InputHandler inputHandler = new InputHandler();
        int seconds = inputHandler.getTimeFromUser();

        TimerTask timerTask = new TimerTask(seconds);

        Thread thread = new Thread(timerTask);
        thread.start();
    }
}