public class TimerTask implements Runnable {
    private int seconds;

    public TimerTask(int seconds) {
        this.seconds = seconds;
    }

    @Override
    public void run() {
        while (seconds >= 0) {
            System.out.println("Қалған уақыт: " + TimeFormatter.format(seconds));

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Таймер тоқтатылды");
                return;
            }

            seconds--;
        }

        System.out.println("Уақыт аяқталды!");
    }
}