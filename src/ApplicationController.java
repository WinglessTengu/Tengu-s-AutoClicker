import java.awt.AWTException;

public class ApplicationController {
    private AutoClicker autoClicker;
    private Runnable stateChangeListener;

    public void setStateChangeListener(Runnable listener) {
        stateChangeListener = listener;
    }

    private void notifyStateChanged() {
        if (stateChangeListener != null) {
            stateChangeListener.run();
        }
    }

    public void start() throws AWTException {
        if (autoClicker != null) {
            return;
        }

        autoClicker = new AutoClicker(
                Settings.getX(),
                Settings.getY(),
                Settings.getInterval(),
                Settings.getClickType()
        );

        autoClicker.start();
        notifyStateChanged();
    }

    public void stop() {
        if (autoClicker != null) {
            autoClicker.stop();
            autoClicker = null;
            notifyStateChanged();
        }
    }

    public void togglePause() {
        if (autoClicker != null) {
            autoClicker.togglePause();
            notifyStateChanged();
        }
    }

    public boolean isRunning() {
        return autoClicker != null && autoClicker.isRunning();
    }

    public boolean isPaused() {
        return autoClicker != null && autoClicker.isPaused();
    }
}