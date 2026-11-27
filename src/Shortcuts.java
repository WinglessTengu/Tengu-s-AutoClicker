import java.awt.event.KeyEvent;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import java.nio.file.Files;
import java.nio.file.Path;

import java.util.EnumMap;
import java.util.Properties;

public class Shortcuts {

    public enum Action {
        START,
        STOP,
        SELECT_POSITION
    }

    private final EnumMap<Action, Integer> shortcuts;
    private final Path configPath;

    public Shortcuts() {
        shortcuts = new EnumMap<>(Action.class);

        configPath = Path.of(
                System.getProperty("user.home"),
                ".tengu-autoclicker",
                "shortcuts.properties"
        );

        setDefaults();
    }

    // Set default shortcuts
    private void setDefaults() {
        shortcuts.put(Action.START, KeyEvent.VK_F6);
        shortcuts.put(Action.STOP, KeyEvent.VK_F8);
        shortcuts.put(Action.SELECT_POSITION, KeyEvent.VK_F9);
    }

    // Get a shortcut
    public int getShortcut(Action action) {
        return shortcuts.get(action);
    }

    // Change a shortcut
    public void setShortcut(Action action, int keyCode) {
        if (keyCode == KeyEvent.VK_UNDEFINED) {
            throw new IllegalArgumentException("Invalid key.");
        }

        shortcuts.put(action, keyCode);
    }

    // Load shortcuts from file
    public void load() throws IOException {
        if (!Files.exists(configPath)) {
            return;
        }

        Properties properties = new Properties();

        try (InputStream input = Files.newInputStream(configPath)) {
            properties.load(input);
        }

        for (Action action : Action.values()) {
            String value = properties.getProperty(action.name());

            if (value == null) {
                continue;
            }

            try {
                int keyCode = Integer.parseInt(value);

                if (keyCode != KeyEvent.VK_UNDEFINED) {
                    shortcuts.put(action, keyCode);
                }
            } catch (NumberFormatException ignored) {
                // Keep the default shortcut
            }
        }
    }

    // Save shortcuts to file
    public void save() throws IOException {
        Properties properties = new Properties();

        for (Action action : Action.values()) {
            properties.setProperty(
                    action.name(),
                    String.valueOf(shortcuts.get(action))
            );
        }

        Files.createDirectories(configPath.getParent());

        try (OutputStream output =
                     Files.newOutputStream(configPath)) {
            properties.store(output, "AutoClicker Shortcuts");
        }
    }

    public boolean isAssigned(int keyCode, Action ignoredAction) {
        for (Action action : Action.values()) {
            if (action != ignoredAction
                    && shortcuts.get(action) == keyCode) {
                return true;
            }
        }

        return false;
    }
}