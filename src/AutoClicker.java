import java.awt.Robot;
import java.awt.event.InputEvent;
import java.util.Random;
import java.util.random.RandomGenerator;
import java.awt.AWTException;
import java.util.concurrent.ThreadLocalRandom;


public class AutoClicker{
    private Integer x;
    private Integer y;
    private int interval;
    private ClickType clickType;
    private volatile boolean running = false;
    private volatile boolean paused = false;
    private final Robot robot;
    private Thread clickThread;
    private final Object pauseLock = new Object();
    private int randomOffset = 0;

    public AutoClicker(Integer x, Integer y, int interval, ClickType clickType) throws AWTException{
        if (interval <= 0) {
            throw new IllegalArgumentException("Interval must be positive.");
        }
        if ((x == null) != (y == null)) {
            throw new IllegalArgumentException("Both coordinates must be provided.");
        }

        this.x = x;
        this.y = y;
        this.interval = interval;
        this.clickType = clickType;
        robot = new Robot();
    }

    public void stop(){
        running = false;
        if (clickThread != null) {
            clickThread.interrupt();
        }
    }

    public void start(){
        if (running){
            return;
        }

        running = true;
        clickThread = new Thread(this::clickLoop);
        clickThread.start();
    }

    public void togglePause(){
        synchronized (pauseLock) {
            paused = !paused;

            if (!paused) {
                pauseLock.notifyAll();
            }
        }
    }

    private void click(){
        switch (clickType){
            case LEFT:
                performClick(InputEvent.BUTTON1_DOWN_MASK);
                break;
            case RIGHT:
                performClick(InputEvent.BUTTON3_DOWN_MASK);
                break;
            case MIDDLE:
                performClick(InputEvent.BUTTON2_DOWN_MASK);
                break;
            case DOUBLE_LEFT:
                performClick(InputEvent.BUTTON1_DOWN_MASK);
                robot.delay(100);
                performClick(InputEvent.BUTTON1_DOWN_MASK);
                break;
            case DOUBLE_MIDDLE:
                performClick(InputEvent.BUTTON2_DOWN_MASK);
                robot.delay(100);
                performClick(InputEvent.BUTTON2_DOWN_MASK);
                break;
            case DOUBLE_RIGHT:
                performClick(InputEvent.BUTTON3_DOWN_MASK);
                robot.delay(100);
                performClick(InputEvent.BUTTON3_DOWN_MASK);
                break;
            default:
                break;
        }
    }

    private void performClick(int button) {
        robot.mousePress(button);
        robot.mouseRelease(button);
    }

    private void move(){
        robot.mouseMove(x, y);
    }

    private void clickLoop() {
        while (running) {

            synchronized (pauseLock) {
                while (paused && running) {
                    try {
                        pauseLock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }

            if (!running) {
                break;
            }

            if (x != null && y != null) {
                move();
            }

            click();

            try {
                int actualInterval = interval;

                if (Settings.isRandomOffsetEnabled()) {
                    randomOffset = ThreadLocalRandom.current().nextInt(
                        Settings.getRandomOffset() + 1
                    );

                    actualInterval += randomOffset;
                }

                Thread.sleep(actualInterval);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public boolean isRunning() {
        return running;
    }

    public boolean isPaused() {
        return paused;
    }

}