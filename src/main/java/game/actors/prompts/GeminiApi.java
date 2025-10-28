package game.actors.prompts;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

/**
 * Handles communication with the Gemini API eg. generate NPC monologues.
 */
public class GeminiApi {

    /**
     * Requests a output from Gemini API from a prompt string.
     *
     * @param prompt prompt string describing the context for the monologue.
     * @return generated monologue text or error message if something went wrong.
     */
    public String getMonologue(String prompt) {
        String apiKey = System.getenv("GOOGLE_API_KEY");
        if (apiKey == null || apiKey.isEmpty()) {
            System.err.println("ERROR: GOOGLE_API_KEY is not set.");
        }
        try {
            Client client = Client.builder().apiKey(apiKey).build();
            String modelId = "gemini-2.5-flash";
            GenerateContentResponse response = client.models.generateContent(modelId, prompt, null);
            String text = response.text();

            if (text == null || text.isEmpty()) {
                System.err.println("ERROR: No response from Gemini API");
            }
            return text;
        } catch (Exception e) {
            System.err.println("ERROR: Gemini API failed to initialise.");
        }
        return "Something went wrong, please try again later.";
    }
}
