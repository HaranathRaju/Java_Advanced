public class LambdaRunnable {
    public static void main(String[] args) {
        Runnable r = () -> System.out.println("Hello from Lambda Runnable!");
        Thread t = new Thread(r);
        t.start();
    }
}