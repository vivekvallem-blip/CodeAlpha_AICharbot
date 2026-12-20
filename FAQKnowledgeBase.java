import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class FAQKnowledgeBase {

    private final Map<String, String> faqs = new LinkedHashMap<>();

    public FAQKnowledgeBase() {
        loadDefaultFAQs();
        loadFAQsFromFile();
    }

    private void loadDefaultFAQs() {

        faqs.put("hello",
                "Hello! Welcome to our Java Chatbot.\n" +
                "I am here to help you with your questions.\n" +
                "You can ask me about Java and programming.\n" +
                "I can also explain AI, NLP and OOP concepts.\n" +
                "Feel free to start a conversation!");

        faqs.put("hi",
                "Hi! Nice to meet you.\n" +
                "I am a Java-based chatbot application.\n" +
                "I can answer predefined frequently asked questions.\n" +
                "You can ask me about programming concepts.\n" +
                "How can I help you today?");

        faqs.put("how are you",
                "I am doing great, thank you for asking!\n" +
                "I am a computer program created using Java.\n" +
                "I am always ready to answer your questions.\n" +
                "I can help explain different technical topics.\n" +
                "What would you like to learn today?");

        faqs.put("your name",
                "I am a Java AI Chatbot.\n" +
                "I am designed to communicate with users.\n" +
                "I use predefined FAQs and rule-based logic.\n" +
                "I can recognize some common questions.\n" +
                "You can ask me about programming topics.");

        faqs.put("who created you",
                "I was created as a Java programming project.\n" +
                "This project demonstrates chatbot development.\n" +
                "It uses Java and object-oriented programming.\n" +
                "It also uses basic NLP techniques.\n" +
                "The project follows a rule-based approach.");

        faqs.put("what is java",
                "Java is a high-level programming language.\n" +
                "It is an object-oriented programming language.\n" +
                "Java was developed by James Gosling at Sun Microsystems.\n" +
                "It is widely used for desktop and web applications.\n" +
                "Java programs can run on different platforms using the JVM.");

        faqs.put("what is oop",
                "OOP stands for Object-Oriented Programming.\n" +
                "It organizes programs using classes and objects.\n" +
                "The four main concepts are inheritance and encapsulation.\n" +
                "The other concepts are polymorphism and abstraction.\n" +
                "OOP helps create reusable and maintainable software.");

        faqs.put("what is python",
                "Python is a high-level programming language.\n" +
                "It is known for its simple and readable syntax.\n" +
                "Python supports object-oriented programming.\n" +
                "It is used in AI, machine learning and web development.\n" +
                "It is also popular for automation and data science.");

        faqs.put("what is nlp",
                "NLP stands for Natural Language Processing.\n" +
                "It is a branch of Artificial Intelligence.\n" +
                "NLP helps computers understand human language.\n" +
                "It is used in chatbots and language translation.\n" +
                "It also helps in speech recognition and text analysis.");

        faqs.put("what is machine learning",
                "Machine Learning is a branch of Artificial Intelligence.\n" +
                "It allows computers to learn from data.\n" +
                "It identifies patterns in information.\n" +
                "It can make predictions using trained models.\n" +
                "It is used in recommendations and fraud detection.");

        faqs.put("what is ai",
                "AI stands for Artificial Intelligence.\n" +
                "It enables computers to perform intelligent tasks.\n" +
                "AI systems can process information and recognize patterns.\n" +
                "It is used in virtual assistants and chatbots.\n" +
                "It is also used in healthcare, education and robotics.");

        faqs.put("what is codealpha",
                "CodeAlpha is an internship and technology organization.\n" +
                "It provides opportunities to work on projects.\n" +
                "Students can improve their programming knowledge.\n" +
                "Internships help develop practical technical skills.\n" +
                "You can learn by completing assigned projects.");

        faqs.put("what is internship",
                "An internship provides practical work experience.\n" +
                "It helps students understand real-world projects.\n" +
                "Interns can improve their technical skills.\n" +
                "They can learn teamwork and problem-solving.\n" +
                "Internships can help prepare students for careers.");

        faqs.put("thank you",
                "You are most welcome!\n" +
                "I am glad I could help you.\n" +
                "Keep learning and practising programming.\n" +
                "Feel free to ask me another question.\n" +
                "Have a wonderful day!");

        faqs.put("bye",
                "Goodbye! It was nice talking with you.\n" +
                "Thank you for using this chatbot.\n" +
                "Keep exploring new programming concepts.\n" +
                "Practise regularly to improve your skills.\n" +
                "Have a great day ahead!");
    }

    private void loadFAQsFromFile() {
        Path path = Path.of("faq.txt");

        if (!Files.exists(path)) {
            return;
        }

        try {
            for (String line : Files.readAllLines(path)) {
                String[] parts = line.split("\\|", 2);

                if (parts.length == 2) {
                    faqs.put(parts[0].trim().toLowerCase(),
                            parts[1].trim().replace("\\n", "\n"));
                }
            }
        } catch (IOException e) {
            System.out.println("Unable to load FAQ file.");
        }
    }

    public String findAnswer(String normalizedQuestion) {
        for (Map.Entry<String, String> entry : faqs.entrySet()) {
            String keyword = entry.getKey().toLowerCase();

            String pattern = ".*\\b" +
                    java.util.regex.Pattern.quote(keyword) +
                    "\\b.*";

            if (normalizedQuestion.matches(pattern)) {
                return entry.getValue();
            }
        }

        return null;
    }
}