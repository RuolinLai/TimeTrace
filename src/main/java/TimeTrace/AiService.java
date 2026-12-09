package TimeTrace;

import java.time.Duration;
import java.util.prefs.Preferences;

import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;

public class AiService {
    // The user's own Groq key, entered in Setting and remembered between runs
    // (stored per Windows user, outside the app folder).
    private static final Preferences PREFS = Preferences.userNodeForPackage(AiService.class);
    private static final String API_KEY_PREF = "groqApiKey";
    private static final String BASE_URL = "https://api.groq.com/openai/v1"; 

    public interface Assistant {
        String chat(String userMessage);
    }

    private static Assistant assistant;
    private static ChatMemory chatMemory;
    private static String currentTaskData;
    private static String keyInUse;

    public static String getApiKey() {
        return PREFS.get(API_KEY_PREF, "");
    }

    public static void setApiKey(String key) {
        PREFS.put(API_KEY_PREF, key.trim());
        try {
            PREFS.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void resetChat(String taskDataJsonOrSummary) {
        currentTaskData = taskDataJsonOrSummary;
        assistant = null;
    }

    private static void buildAssistant(String apiKey) {
        String taskDataJsonOrSummary = currentTaskData;
        ChatLanguageModel model = OpenAiChatModel.builder()
                .apiKey(apiKey)
                .baseUrl(BASE_URL)
                .modelName("openai/gpt-oss-120b")
                .timeout(Duration.ofSeconds(30))
                .build();

        chatMemory = MessageWindowChatMemory.withMaxMessages(15);

        if (taskDataJsonOrSummary != null && !taskDataJsonOrSummary.isBlank()) {
            String systemPrompt = "You are a friendly and concise time management and focus analysis assistant. " +
                "You have access to the user's task data for today:\n" + taskDataJsonOrSummary + "\n\n" +
                "INSTRUCTIONS FOR YOUR RESPONSES:\n" +
                "1. Do NOT dump, list, or print all the raw task data in your answers. Keep the data internal.\n" +
                "2. Provide natural, conversational, and human-friendly summaries or insights.\n" +
                "3. Only mention specific data points (such as exact times, durations, or distraction reasons) when they are strictly necessary to support your point or answer the user's specific question.\n" +
                "4. Keep your answers clear, concise, and easy to read. Do not use Markdown, bold text, or headings.";
            
            chatMemory.add(SystemMessage.from(systemPrompt));
        }

        assistant = AiServices.builder(Assistant.class)
                .chatLanguageModel(model)
                .chatMemory(chatMemory)
                .build();
        keyInUse = apiKey;
    }

    public static String getAiReading(String question) {
        if (question == null || question.isBlank()){
            return "No blank input allowed";
        }
        String apiKey = getApiKey();
        if (apiKey.isBlank()) {
            return "Please enter your Groq API key in Setting first.";
        }
        try {
            if (assistant == null || !apiKey.equals(keyInUse)) {
                buildAssistant(apiKey);
            }
            String rawResponse = assistant.chat(question);
            

            String cleanResponse = rawResponse
                .replaceAll("[#*`_]", "")
                .replaceAll("(?m)^\\*\\s+", "");

            return cleanResponse;
        } catch (Exception e) {
            e.printStackTrace();
            return "error: plz check your internet connection or API key.";
        }
    }
}