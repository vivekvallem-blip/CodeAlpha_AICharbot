import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JButton clearButton;

    private final ChatbotEngine chatbot = new ChatbotEngine();

    private static final String HISTORY_FILE = "chat_history.txt";

    public Main() {
        setTitle("CodeAlpha AI Chatbot");
        setSize(650, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(450, 450));

        createInterface();

        addMessage("Bot",
                "Hello! Welcome to CodeAlpha AI Chatbot.\n"
                + "Ask me about Java, OOP, AI, NLP, Python or internships.");

        setVisible(true);
    }

    private void createInterface() {
        setLayout(new BorderLayout(10, 10));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(35, 65, 110));
        header.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel title = new JLabel("CodeAlpha AI Chatbot");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 23));

        JLabel subtitle = new JLabel("Your Java-based Virtual Assistant");
        subtitle.setForeground(new Color(220, 230, 245));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        // Chat display area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));
        chatArea.setBackground(new Color(248, 250, 253));
        chatArea.setForeground(new Color(35, 45, 60));
        chatArea.setMargin(new Insets(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(chatArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);

        // Input area
        JPanel bottomPanel = new JPanel(new BorderLayout(8, 8));
        bottomPanel.setBorder(new EmptyBorder(10, 15, 15, 15));
        bottomPanel.setBackground(Color.WHITE);

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 15));
        inputField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 200, 215)),
                new EmptyBorder(10, 10, 10, 10)
        ));

        sendButton = new JButton("Send");
        sendButton.setFont(new Font("Arial", Font.BOLD, 14));
        sendButton.setForeground(Color.WHITE);
        sendButton.setBackground(new Color(35, 105, 190));
        sendButton.setFocusPainted(false);

        clearButton = new JButton("Clear Chat");
        clearButton.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(clearButton);
        buttonPanel.add(sendButton);

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        // Button actions
        sendButton.addActionListener(e -> sendMessage());

        inputField.addActionListener(e -> sendMessage());

        clearButton.addActionListener(e -> {
            chatArea.setText("");
            addMessage("Bot", "Chat cleared! How can I help you?");
        });
    }

    private void sendMessage() {
        String message = inputField.getText().trim();

        if (message.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a message.",
                    "Empty Message",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        addMessage("You", message);
        saveMessage("You", message);

        String response = chatbot.getResponse(message);

        addMessage("Bot", response);
        saveMessage("Bot", response);

        inputField.setText("");
        inputField.requestFocus();
    }

    private void addMessage(String sender, String message) {
        chatArea.append(sender + ":\n" + message + "\n\n");
        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }

    private void saveMessage(String sender, String message) {
        try (FileWriter writer = new FileWriter(HISTORY_FILE, true)) {
            String time = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
            );

            writer.write("[" + time + "] " + sender + ": "
                    + message.replace("\n", " ") + System.lineSeparator());

        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Could not save chat history: " + e.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}