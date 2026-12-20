import java.util.Arrays;
import java.util.Locale;

public class ChatbotEngine {

    private final FAQKnowledgeBase knowledgeBase;

    public ChatbotEngine() {
        knowledgeBase = new FAQKnowledgeBase();
    }

    // NLP: Normalize the user's text
    private String normalizeText(String text) {
        return text.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9\\s]", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }

    // NLP: Split the sentence into individual words
    private String[] tokenize(String text) {
        if (text.isBlank()) {
            return new String[0];
        }

        return text.split("\\s+");
    }

    public String getResponse(String userMessage) {
        if (userMessage == null || userMessage.isBlank()) {
            return "Please type a message so I can help you.";
        }

        String normalized = normalizeText(userMessage);
        String[] words = tokenize(normalized);

        // First, search the FAQ knowledge base
        String faqAnswer = knowledgeBase.findAnswer(normalized);

        if (faqAnswer != null) {
            return faqAnswer;
        }

        // Rule-based intent detection
        if (containsAny(words, "hello", "hi", "hey", "greetings")) {
            return "Hello! Welcome. What would you like to know?";
        }

        if (containsAny(words, "help", "support")) {
            return "I can answer questions about Java, OOP, AI, NLP, Python, Machine Learning and internships.";
        }

        if (containsAny(words, "java", "programming", "coding")) {
            return "Java is an object-oriented programming language. You can use it to develop desktop, web and enterprise applications.";
        }

        if (containsAny(words, "internship", "intern")) {
            return "An internship helps students gain practical experience. Keep learning, practising and building projects!";
        }

        if (containsAny(words, "weather", "temperature")) {
            return "I cannot access live weather information, but you can check a weather application for current conditions.";
        }

        if (containsAny(words, "time", "date")) {
            return "The current system date and time is: " + java.time.LocalDateTime.now();
        }

        if (containsAny(words, "thanks", "thank")) {
            return "You're welcome! Feel free to ask me another question.";
        }

        if (containsAny(words, "bye", "goodbye")) {
            return "Goodbye! Thank you for chatting with me.";
        }

        return "Sorry, I don't have an answer for that yet. Try asking me about Java, OOP, AI, NLP or internships.";
    }

    private boolean containsAny(String[] words, String... keywords) {
        return Arrays.stream(words)
                .anyMatch(word -> Arrays.asList(keywords).contains(word));
    }
}