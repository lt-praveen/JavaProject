import java.util.Scanner;

public class ChatBot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Creating chatbot object
        SimpleChatBot bot = new SimpleChatBot();

        System.out.println("===== SIMPLE CHAT BOT =====");
        System.out.println("Type 'exit' to quit.\n");

        while (true) {
            System.out.print("You: ");
            String userInput = sc.nextLine().toLowerCase().trim();

            if (userInput.equals("exit")) {
                System.out.println("Bot: Goodbye! Have a nice day.");
                break;
            }

            try {
                String response = bot.getResponse(userInput);
                System.out.println("Bot: " + response);
            } catch (Exception e) {
                System.out.println("Bot: Sorry, something went wrong.");
            }
        }

        sc.close();
    }
}
