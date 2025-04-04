package apiOperations;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class DrawCompletions extends AbstractOpenAIRequest {
    private String prompt;
    private String user; // your NETID or system username

    public DrawCompletions(String apiKey, String model, String prompt, String user) {
        super(apiKey, model); // Pass apiKey and model to the abstract class constructor
        this.prompt = prompt;
        this.user = user;
    }

    @Override
    protected JSONObject constructRequestBody() throws JSONException {
        JSONObject body = new JSONObject();
        body.put("model", model);
        body.put("prompt", prompt);
        body.put("size", "1024x1024");
        body.put("user", user);

        return body;
    }

    @Override
    protected String parseResponse(String jsonResponse) {
        try {
            JSONObject json = new JSONObject(jsonResponse);
            JSONArray dataArray = json.getJSONArray("data");
            if (dataArray.length() > 0) {
                return dataArray.getJSONObject(0).getString("url");
            } else {
                return "No image URL found in response.";
            }
        } catch (JSONException e) {
            return "Unable to parse OpenAI JSON response: " + e.getMessage();
        }
    }
}
