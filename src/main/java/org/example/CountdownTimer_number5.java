package org.example;

public class CountdownTimer_number5 implements Task{
    private volatile boolean running = false;
    private Thread timerThread;
    private int seconds;

    public CountdownTimer_number5(int seconds) {
        if (seconds < 0){
            throw new IllegalArgumentException("Seconds must be a positive integer");
        }
        this.seconds = seconds;
    }


    @Override
    public void start() {
        if (running){
            System.out.println("Timer is already running");
            return;
        }

        running = true;
        timerThread = new Thread( () -> {
            int current = seconds;
            while (running && current >= 0){
                System.out.println(current);
                if (current == 0) break;
                try{
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
                current--;
            }
            running = false;
            System.out.println("Timer stopped");
        });
        timerThread.start();
    }

    @Override
    public void stop() {
        running = false;
        if (timerThread != null && timerThread.isAlive()){
            timerThread.interrupt();
        }
        System.out.println("Timer stopped");
    }
}
