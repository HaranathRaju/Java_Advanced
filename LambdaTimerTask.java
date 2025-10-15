import java.util.*;

public class LambdaTimerTask {
    public static void main(String[] args) {
        Timer timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                Runnable task = () -> System.out.println("Task Executed!");
                task.run();
            }
        }, 0, 2000);
    }
}