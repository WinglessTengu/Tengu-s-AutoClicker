
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JTabbedPane;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.JCheckBox;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.IOException;

public class GUI {
    private JFrame frame;

    private Shortcuts shortcuts;
    private ApplicationController controller;
    private ShortcutListener shortcutListener;
    private CoordinateSelector coordinateSelector;

    private JButton startButton;
    private JButton pauseButton;
    private JButton stopButton;

    private JButton selectedShortcutButton;
    private Shortcuts.Action selectedAction;

    public GUI() {
        frame = new JFrame();
        frame.setTitle("Tengu's AutoClicker");
        frame.setSize(500, 400);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(
                JFrame.DO_NOTHING_ON_CLOSE
        );
        frame.setLocationRelativeTo(null);

        controller = new ApplicationController();

        // Main panel
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        frame.add(panel);

        // Tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();

        // AutoClicker tab
        JPanel autoClickerPanel = new JPanel(
                new BorderLayout(0, 10)
        );

        JPanel settingsPanel = new JPanel();
        settingsPanel.setLayout(
                new javax.swing.BoxLayout(
                        settingsPanel,
                        javax.swing.BoxLayout.Y_AXIS
                )
        );

        // Coordinate section
        JPanel coordinateSection = new JPanel(
                new BorderLayout(0, 5)
        );

        // Coordinate panel
        JPanel coordinatePanel = new JPanel(
                new GridLayout(1, 2, 5, 5)
        );

        coordinatePanel.setBorder(
                BorderFactory.createEmptyBorder(0, 15, 0, 15)
        );

        // X coordinate
        JPanel xPanel = new JPanel(new GridLayout(2, 1));
        xPanel.add(new JLabel("X coordinate:"));

        JTextField xField = new JTextField();
        xField.setHorizontalAlignment(SwingConstants.CENTER);

        xPanel.add(xField);

        // Y coordinate
        JPanel yPanel = new JPanel(new GridLayout(2, 1));
        yPanel.add(new JLabel("Y coordinate:"));

        JTextField yField = new JTextField();
        yField.setHorizontalAlignment(SwingConstants.CENTER);

        yPanel.add(yField);

        coordinatePanel.add(xPanel);
        coordinatePanel.add(yPanel);

        coordinatePanel.setPreferredSize(
                new java.awt.Dimension(450, 84)
        );

        // Coordinate buttons
        JPanel buttonPanel = new JPanel(
                new java.awt.GridBagLayout()
        );

        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(0, 15, 0, 15)
        );

        JButton selectPositionButton =
                new JButton("Select position");

        JButton resetPositionButton =
                new JButton("Reset coordinates");

        java.awt.GridBagConstraints gbc =
                new java.awt.GridBagConstraints();

        gbc.weightx = 0.5;
        gbc.anchor = java.awt.GridBagConstraints.NORTH;

        gbc.gridx = 0;
        buttonPanel.add(selectPositionButton, gbc);

        gbc.gridx = 1;
        buttonPanel.add(resetPositionButton, gbc);

        // Combine coordinate fields and buttons
        coordinateSection.add(
                coordinatePanel,
                BorderLayout.NORTH
        );

        coordinateSection.add(
                buttonPanel,
                BorderLayout.CENTER
        );

        // Options panel
        JPanel optionsPanel = new JPanel(
                new GridLayout(3, 1, 5, 5)
        );

        // Interval
        JPanel intervalPanel = new JPanel(
                new GridLayout(1, 2, 5, 5)
        );

        JTextField intervalField = new JTextField("100");
        intervalField.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        intervalPanel.add(new JLabel("Click interval (ms):"));
        intervalPanel.add(intervalField);

        // Random offset
        JPanel randomOffsetPanel = new JPanel(
                new GridLayout(1, 2, 5, 5)
        );

        JPanel randomOffsetLabelPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 0, 0)
        );

        JLabel randomOffsetLabel =
                new JLabel("Random offset (ms):");

        JCheckBox randomOffsetCheckBox =
                new JCheckBox("");

        randomOffsetLabelPanel.add(randomOffsetLabel);
        randomOffsetLabelPanel.add(randomOffsetCheckBox);

        JTextField randomOffsetField = new JTextField("0");
        randomOffsetField.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        randomOffsetField.setEnabled(false);

        randomOffsetCheckBox.addActionListener(e -> {
            randomOffsetField.setEnabled(
                    randomOffsetCheckBox.isSelected()
            );
        });

        randomOffsetPanel.add(randomOffsetLabelPanel);
        randomOffsetPanel.add(randomOffsetField);

        // Click type
        JPanel clickTypePanel = new JPanel(
                new GridLayout(1, 2, 5, 5)
        );

        JComboBox<ClickType> clickTypeBox =
                new JComboBox<>(ClickType.values());

        clickTypePanel.add(new JLabel("Click type:"));
        clickTypePanel.add(clickTypeBox);

        // Add option rows
        optionsPanel.add(intervalPanel);
        optionsPanel.add(randomOffsetPanel);
        optionsPanel.add(clickTypePanel);

        // Keep sections at their preferred heights
        coordinateSection.setAlignmentX(
                JPanel.LEFT_ALIGNMENT
        );

        optionsPanel.setAlignmentX(
                JPanel.LEFT_ALIGNMENT
        );

        coordinateSection.setMaximumSize(
                new java.awt.Dimension(
                        Integer.MAX_VALUE,
                        coordinateSection.getPreferredSize().height
                )
        );

        optionsPanel.setMaximumSize(
                new java.awt.Dimension(
                        Integer.MAX_VALUE,
                        optionsPanel.getPreferredSize().height
                )
        );

        // Add sections
        settingsPanel.add(coordinateSection);
        settingsPanel.add(javax.swing.Box.createVerticalStrut(60));
        settingsPanel.add(optionsPanel);
        settingsPanel.add(javax.swing.Box.createVerticalGlue());

        autoClickerPanel.add(
                settingsPanel,
                BorderLayout.CENTER
        );

        // Control buttons
        JPanel controlPanel = new JPanel(
                new GridLayout(1, 3, 5, 5)
        );

        controlPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 0, 0, 0)
        );

        startButton = new JButton("Start");
        pauseButton = new JButton("Pause");
        stopButton = new JButton("Stop");

        controlPanel.add(startButton);
        controlPanel.add(pauseButton);
        controlPanel.add(stopButton);

        autoClickerPanel.add(controlPanel, BorderLayout.SOUTH);

        // Initial button states
        updateControlButtons();

        // Listen for state changes, including global shortcuts
        controller.setStateChangeListener(() ->
                SwingUtilities.invokeLater(
                        this::updateControlButtons
                )
        );

        // Start button
        startButton.addActionListener(e -> {
            try {
                int interval = Integer.parseInt(
                        intervalField.getText().trim()
                );

                if (interval <= 0) {
                    throw new NumberFormatException();
                }

                // Read random offset
                boolean randomOffsetEnabled =
                        randomOffsetCheckBox.isSelected();

                int randomOffset = 0;

                if (randomOffsetEnabled) {
                    randomOffset = Integer.parseInt(
                            randomOffsetField.getText().trim()
                    );

                    if (randomOffset < 0) {
                        throw new IllegalArgumentException(
                                "Random offset cannot be negative."
                        );
                    }

                    if (randomOffset > Integer.MAX_VALUE - interval) {
                        throw new IllegalArgumentException(
                                "Interval plus random offset is too large."
                        );
                    }
                }

                String xText = xField.getText().trim();
                String yText = yField.getText().trim();

                if (xText.isEmpty() && yText.isEmpty()) {
                    Settings.setX(null);
                    Settings.setY(null);
                } else if (!xText.isEmpty() && !yText.isEmpty()) {
                    Settings.setX(Integer.parseInt(xText));
                    Settings.setY(Integer.parseInt(yText));
                } else {
                    throw new IllegalArgumentException(
                            "Enter both X and Y coordinates, or leave both empty."
                    );
                }

                Settings.setInterval(interval);

                Settings.setRandomOffsetEnabled(
                        randomOffsetEnabled
                );

                Settings.setRandomOffset(randomOffset);

                Settings.setClickType(
                        (ClickType) clickTypeBox.getSelectedItem()
                );

                controller.start();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        frame,
                        "Please enter valid numbers. "
                                + "Interval must be positive and offset "
                                + "must be non-negative.",
                        "Invalid input",
                        JOptionPane.ERROR_MESSAGE
                );
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage(),
                        "Invalid input",
                        JOptionPane.ERROR_MESSAGE
                );
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // Pause button
        pauseButton.addActionListener(e -> {
            controller.togglePause();
        });

        // Stop button
        stopButton.addActionListener(e -> {
            controller.stop();
        });

        // Shortcuts
        shortcuts = new Shortcuts();

        try {
            shortcuts.load();
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Coordinate selector
        coordinateSelector = new CoordinateSelector(
                (x, y) -> {
                    xField.setText(String.valueOf(x));
                    yField.setText(String.valueOf(y));

                    Settings.setX(x);
                    Settings.setY(y);

                    selectPositionButton.setText("Select position");
                }
        );

        shortcutListener = new ShortcutListener(
                shortcuts,
                controller,
                () -> startCoordinateSelection(
                        selectPositionButton
                ),
                () -> startButton.doClick()
        );

        try {
            shortcutListener.start();
        } catch (Exception e) {
            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    frame,
                    "Could not register global shortcuts: "
                            + e.getMessage(),
                    "Shortcut error",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        // Select position button action
        selectPositionButton.addActionListener(e -> {
            startCoordinateSelection(selectPositionButton);
        });

        // Reset coordinates button action
        resetPositionButton.addActionListener(e -> {
            coordinateSelector.stop();

            xField.setText("");
            yField.setText("");

            Settings.setX(null);
            Settings.setY(null);

            selectPositionButton.setText("Select position");
        });

        // Shortcuts panel
        JPanel shortcutsPanel = new JPanel(
                new GridLayout(3, 2, 10, 10)
        );

        shortcutsPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        addShortcutRow(
                shortcutsPanel,
                "Start / Pause:",
                Shortcuts.Action.START
        );

        addShortcutRow(
                shortcutsPanel,
                "Stop:",
                Shortcuts.Action.STOP
        );

        addShortcutRow(
                shortcutsPanel,
                "Select position:",
                Shortcuts.Action.SELECT_POSITION
        );

        // Add tabs
        tabbedPane.addTab("AutoClicker", autoClickerPanel);
        tabbedPane.addTab("Shortcuts", shortcutsPanel);

        panel.add(tabbedPane, BorderLayout.CENTER);

        // Window closing
        frame.addWindowListener(
                new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(
                            java.awt.event.WindowEvent e
                    ) {
                        coordinateSelector.stop();
                        shortcutListener.stop();
                        controller.stop();
                        frame.dispose();
                    }
                }
        );

        frame.setVisible(true);
    }

    private void updateControlButtons() {
        boolean running = controller.isRunning();

        startButton.setEnabled(!running);
        pauseButton.setEnabled(running);
        stopButton.setEnabled(running);
    }

    private void startCoordinateSelection(JButton button) {
        button.setText("Click anywhere...");

        coordinateSelector.start();
    }

    private void addShortcutRow(
            JPanel panel,
            String label,
            Shortcuts.Action action
    ) {
        JLabel shortcutLabel = new JLabel(label);

        JButton shortcutButton = new JButton(
                getShortcutText(action)
        );

        shortcutButton.addActionListener(e -> {
            if (selectedShortcutButton != null) {
                updateShortcutButton(
                        selectedShortcutButton,
                        selectedAction
                );
            }

            selectedShortcutButton = shortcutButton;
            selectedAction = action;

            shortcutButton.setText("Press a key...");
            shortcutButton.requestFocusInWindow();
        });

        shortcutButton.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (selectedShortcutButton != shortcutButton) {
                    return;
                }

                e.consume();

                int keyCode = e.getKeyCode();

                // Escape cancels rebinding
                if (keyCode == KeyEvent.VK_ESCAPE) {
                    cancelRebinding();
                    return;
                }

                // Ignore modifier-only presses
                if (keyCode == KeyEvent.VK_CONTROL
                        || keyCode == KeyEvent.VK_SHIFT
                        || keyCode == KeyEvent.VK_ALT
                        || keyCode == KeyEvent.VK_ALT_GRAPH
                        || keyCode == KeyEvent.VK_META) {
                    return;
                }

                // Prevent duplicate shortcuts
                if (shortcuts.isAssigned(keyCode, action)) {
                    shortcutButton.setText("Already used!");

                    selectedShortcutButton = null;
                    selectedAction = null;
                    return;
                }

                shortcuts.setShortcut(action, keyCode);

                try {
                    shortcuts.save();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }

                updateShortcutButton(shortcutButton, action);

                selectedShortcutButton = null;
                selectedAction = null;
            }
        });

        panel.add(shortcutLabel);
        panel.add(shortcutButton);
    }

    private String getShortcutText(Shortcuts.Action action) {
        return KeyEvent.getKeyText(
                shortcuts.getShortcut(action)
        );
    }

    private void updateShortcutButton(
            JButton button,
            Shortcuts.Action action
    ) {
        button.setText(getShortcutText(action));
    }

    private void cancelRebinding() {
        if (selectedShortcutButton != null) {
            updateShortcutButton(
                    selectedShortcutButton,
                    selectedAction
            );
        }

        selectedShortcutButton = null;
        selectedAction = null;
    }
}
