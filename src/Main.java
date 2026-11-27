import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        System.setProperty("jnativehook.lib.path", "/tmp");

        SwingUtilities.invokeLater(GUI::new);
    }
}