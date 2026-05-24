import java.util.Scanner;

class ChatBot {

    public String getResponse(String message) {

        message = message.toLowerCase();

        if(message.contains("hello") || message.contains("hi")) {
            return "Hello! How can I help you?";
        }

        else if(message.contains("name")) {
            return "I am AI ChatBot.";
        }

        else if(message.contains("college")) {
            return "I can answer your questions about college.";
        }

        else if(message.contains("java")) {
            return "Java is an object-oriented programming language.";
        }

        else if(message.contains("bye")) {
            return "Goodbye! Have a nice day.";
        }

        else {
            return "Sorry, I don't understand.";
        }
    }
}

public class AIChatBot {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            ChatBot bot = new ChatBot();
            
            System.out.println("===== AI CHATBOT =====");
            System.out.println("Type 'bye' to exit");
            
            while(true) {
                
                System.out.print("You: ");
                String userInput = sc.nextLine();
                
                String response = bot.getResponse(userInput);
                
                System.out.println("Bot: " + response);
                
                if(userInput.equalsIgnoreCase("bye")) {
                    break;
                }
            }
        }
    }
}