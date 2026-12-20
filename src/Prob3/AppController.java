package Prob3;

import javax.swing.*;
import java.awt.*;

public class AppController extends JFrame {
    public enum Screen {
        LOGIN, REMARKS, GRADES
    }

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel cards = new JPanel(cardLayout);

    private final LoginPanel loginPanel;
    private final InfoPanel remarksPanel;
    private final InfoPanel gradesPanel;

    private boolean isLoggedIn = false;
    private String currentUser = null;
    private Screen pendingScreen = null;

    public AppController() {
        setTitle("Protected Screens Demo");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 350);
        setLocationRelativeTo(null);

        loginPanel = new LoginPanel(this::handleLoginAttempt);
        remarksPanel = new InfoPanel("Remarks");
        gradesPanel = new InfoPanel("Grades");

        cards.add(loginPanel, Screen.LOGIN.name());
        cards.add(remarksPanel, Screen.REMARKS.name());
        cards.add(gradesPanel, Screen.GRADES.name());

        add(buildTopNavBar(), BorderLayout.NORTH);
        add(cards, BorderLayout.CENTER);

        showScreen(Screen.LOGIN);
    }

    private JPanel buildTopNavBar() {
        JPanel nav = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton loginBtn = new JButton("Login");
        JButton remarksBtn = new JButton("Remarks");
        JButton gradesBtn = new JButton("Grades");

        loginBtn.addActionListener(e -> showScreen(Screen.LOGIN));
        remarksBtn.addActionListener(e -> navigateTo(Screen.REMARKS));
        gradesBtn.addActionListener(e -> navigateTo(Screen.GRADES));

        nav.add(loginBtn);
        nav.add(remarksBtn);
        nav.add(gradesBtn);
        return nav;
    }

    public void navigateTo(Screen target) {
        if ((target == Screen.REMARKS || target == Screen.GRADES) && !isLoggedIn) {
            this.pendingScreen = target;
            loginPanel.setStatusMessage("Please log in to view " + target + ".");
            showScreen(Screen.LOGIN);
            return;
        }
        showScreen(target);
    }

    private void handleLoginAttempt(String username, String password) {
        if (username != null && !username.isBlank() && password != null && !password.isBlank()) {
            this.isLoggedIn = true;
            this.currentUser = username.trim();
            loginPanel.clearFields();

            if (pendingScreen != null) {
                Screen next = pendingScreen;
                pendingScreen = null;
                showScreen(next);
            } else {
                showScreen(Screen.GRADES);
            }
        } else {
            loginPanel.setStatusMessage("Invalid credentials. Try again.");
        }
    }

    private void showScreen(Screen screen) {
        if (screen == Screen.REMARKS) {
            remarksPanel.populateText(buildRemarksText(currentUser));
        } else if (screen == Screen.GRADES) {
            gradesPanel.populateText(buildGradesText(currentUser));
        }
        cardLayout.show(cards, screen.name());
    }

    private String buildRemarksText(String user) {
        return "Remarks for " + user + ":\n"
                + "- Strong participation in lab discussions.\n"
                + "- Completed all design & UML refactoring exercises on time.";
    }

    private String buildGradesText(String user) {
        return "Grades for " + user + ":\n"
                + "- Lab 1 (Static Modeling): A\n"
                + "- Lab 2 (Associations & Refactoring): A-\n"
                + "- Lab 4 (Sequence Diagrams & Patterns): A";
    }

    @FunctionalInterface
    interface LoginCallback {
        void onLogin(String username, String password);
    }

    static class LoginPanel extends JPanel {
        private final JTextField userField = new JTextField(15);
        private final JPasswordField passField = new JPasswordField(15);
        private final JLabel statusLabel = new JLabel(" ");

        LoginPanel(LoginCallback callback) {
            setLayout(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(6, 6, 6, 6);
            gbc.fill = GridBagConstraints.HORIZONTAL;

            JButton submitBtn = new JButton("Log In");
            submitBtn.addActionListener(e ->
                    callback.onLogin(userField.getText(), new String(passField.getPassword()))
            );

            gbc.gridx = 0; gbc.gridy = 0; add(new JLabel("Username:"), gbc);
            gbc.gridx = 1; add(userField, gbc);

            gbc.gridx = 0; gbc.gridy = 1; add(new JLabel("Password:"), gbc);
            gbc.gridx = 1; add(passField, gbc);

            gbc.gridx = 1; gbc.gridy = 2; add(submitBtn, gbc);

            gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
            statusLabel.setForeground(Color.RED);
            add(statusLabel, gbc);
        }

        void setStatusMessage(String msg) {
            statusLabel.setText(msg);
        }

        void clearFields() {
            userField.setText("");
            passField.setText("");
            statusLabel.setText(" ");
        }
    }

    static class InfoPanel extends JPanel {
        private final JTextArea textArea = new JTextArea(10, 38);

        InfoPanel(String title) {
            setLayout(new BorderLayout(8, 8));
            setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            add(new JLabel(title, SwingConstants.LEFT), BorderLayout.NORTH);

            textArea.setEditable(false);
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);
            add(new JScrollPane(textArea), BorderLayout.CENTER);
        }

        void populateText(String content) {
            textArea.setText(content);
            textArea.setCaretPosition(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AppController().setVisible(true));
    }
}
