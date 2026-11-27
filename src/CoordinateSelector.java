
import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.mouse.NativeMouseEvent;
import com.github.kwhat.jnativehook.mouse.NativeMouseListener;

import java.util.function.BiConsumer;

import javax.swing.SwingUtilities;

public class CoordinateSelector implements NativeMouseListener {

    private final BiConsumer<Integer, Integer> onPositionSelected;

    private volatile boolean selecting = false;

    public CoordinateSelector(
            BiConsumer<Integer, Integer> onPositionSelected
    ) {
        this.onPositionSelected = onPositionSelected;
    }

    public void start() {
        if (selecting) {
            return;
        }

        selecting = true;
        GlobalScreen.addNativeMouseListener(this);
    }

    public void stop() {
        if (!selecting) {
            return;
        }

        selecting = false;
        GlobalScreen.removeNativeMouseListener(this);
    }

    @Override
    public void nativeMouseClicked(NativeMouseEvent e) {
        if (!selecting) {
            return;
        }

        int x = e.getX();
        int y = e.getY();

        stop();

        // Update GUI components on the Swing Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            onPositionSelected.accept(x, y);
        });
    }

    @Override
    public void nativeMousePressed(NativeMouseEvent e) {
        // Not needed
    }

    @Override
    public void nativeMouseReleased(NativeMouseEvent e) {
        // Not needed
    }
}
