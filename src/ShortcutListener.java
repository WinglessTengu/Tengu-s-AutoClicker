
import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.NativeHookException;
import com.github.kwhat.jnativehook.keyboard.NativeKeyEvent;
import com.github.kwhat.jnativehook.keyboard.NativeKeyListener;

import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Set;

import javax.swing.SwingUtilities;

public class ShortcutListener implements NativeKeyListener {

    private final Shortcuts shortcuts;
    private final ApplicationController controller;
    private final Runnable selectPositionAction;
    private final Runnable startAction;

    private final Set<Integer> pressedKeys = new HashSet<>();

    private boolean running = false;

    public ShortcutListener(
            Shortcuts shortcuts,
            ApplicationController controller,
            Runnable selectPositionAction,
            Runnable startAction
    ) {
        this.shortcuts = shortcuts;
        this.controller = controller;
        this.selectPositionAction = selectPositionAction;
        this.startAction = startAction;
    }

    public void start() throws NativeHookException {
        if (running) {
            return;
        }

        GlobalScreen.registerNativeHook();
        GlobalScreen.addNativeKeyListener(this);

        running = true;
    }

    public void stop() {
        if (!running) {
            return;
        }

        GlobalScreen.removeNativeKeyListener(this);

        try {
            GlobalScreen.unregisterNativeHook();
        } catch (NativeHookException e) {
            e.printStackTrace();
        }

        pressedKeys.clear();
        running = false;
    }

    @Override
    public void nativeKeyPressed(NativeKeyEvent e) {
        if (!pressedKeys.add(e.getKeyCode())) {
            return;
        }

        String pressedKey =
                NativeKeyEvent.getKeyText(e.getKeyCode());

        for (Shortcuts.Action action : Shortcuts.Action.values()) {

            String assignedKey = KeyEvent.getKeyText(
                    shortcuts.getShortcut(action)
            );

            if (pressedKey.equalsIgnoreCase(assignedKey)) {
                executeAction(action);
                break;
            }
        }
    }

    @Override
    public void nativeKeyReleased(NativeKeyEvent e) {
        pressedKeys.remove(e.getKeyCode());
    }

    @Override
    public void nativeKeyTyped(NativeKeyEvent e) {
        // Not needed for our shortcuts
    }

    private void executeAction(Shortcuts.Action action) {
        switch (action) {
            case START:
            SwingUtilities.invokeLater(() -> {
                if (controller.isRunning()) {
                    controller.togglePause();
                } else {
                    startAction.run();
                }
            });
            break;

            case STOP:
                controller.stop();
                break;

            case SELECT_POSITION:
                if (selectPositionAction != null) {
                    SwingUtilities.invokeLater(
                            selectPositionAction
                    );
                }
                break;
        }
    }
}
