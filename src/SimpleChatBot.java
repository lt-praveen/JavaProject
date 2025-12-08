import java.util.HashMap;
import java.util.Map;
import java.io.*;

public class SimpleChatBot implements ResponseProvider {

    private Map<String, String> knowledgeBase;

    // Constructor (CO4)
    public SimpleChatBot() {
        knowledgeBase = new HashMap<>();
        loadDefaultResponses();
        loadFromFile();   // optional — CO6 File I/O
    }

    // Load predefined responses (CO1, CO2, CO3)
    private void loadDefaultResponses() {
        knowledgeBase.put("hi", "Hello! How can I help you?");
        knowledgeBase.put("hello", "Hi there!");
        knowledgeBase.put("how are you", "I'm functioning perfectly in Java!");
        knowledgeBase.put("your name", "I am SimpleChatBot created in Java.");
        knowledgeBase.put("what is java", "Java is an object-oriented programming language.");
        knowledgeBase.put("bye", "Goodbye! Come back soon.");
        //knowledgeBase.put("Who built you?", "Praveen, Dharani, Akilesh, Chandu");
    }

    // Load additional responses from a text file (optional CO6)
    private void loadFromFile() {
        File file = new File("responses.txt");

        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("=");
                if (parts.length == 2) {
                    knowledgeBase.put(parts[0].trim().toLowerCase(),
                            parts[1].trim());
                }
            }

        } catch (IOException e) {
            System.out.println("Could not load custom responses.");
        }
    }

    // Search & return response (CO3: Strings, CO2: Searching logic)
    @Override
    public String getResponse(String input) throws Exception {

        // Exact match
        if (knowledgeBase.containsKey(input)) {
            return knowledgeBase.get(input);
        }

        // Pattern-based match (CO3)
        for (String key : knowledgeBase.keySet()) {
            if (input.contains(key)) {
                return knowledgeBase.get(key);
            }
        }

        return "Sorry, I didn't understand that.";
    }
}
