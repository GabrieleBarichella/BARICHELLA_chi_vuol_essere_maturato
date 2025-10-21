import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.jsoup.Jsoup;

public class ApiClient {
    private final HttpClient client = HttpClient.newHttpClient();

    public HashMap<String, String[]> fetchQuestions(int amount, String difficulty, String type) {
        //String url = "https://opentdb.com/api.php?amount=" + amount + "&difficulty=" + difficulty + "&type=" + type;
        String url = "https://opentdb.com/api.php?amount=" + amount + "&category=31&difficulty=" + difficulty + "&type=" + type;

        HttpRequest request = HttpRequest.newBuilder()
                .header("Content-Type", "application/json")
                .uri(java.net.URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response;
        try{ response = client.send(request, HttpResponse.BodyHandlers.ofString()); }
        catch (IOException | InterruptedException e) { System.out.println("Error:" +  e.getMessage()); return null; }

        Gson gson = new Gson();
        ApiResponse apiResponse = gson.fromJson(response.body(), ApiResponse.class);

        if(apiResponse.response_code != 0) {
            System.out.println("Error: " + apiResponse.response_code);
            return null;
        }

        HashMap<String, String[]> elements = new HashMap<>();
        for (ApiQuestions question : apiResponse.results){
            for(int i = 0; i < question.incorrect_answers.length; i++)
                question.incorrect_answers[i] = Jsoup.parse(question.incorrect_answers[i]).text();
            ArrayList<String> answersList = new ArrayList<>(Arrays.asList(question.incorrect_answers));
            answersList.add(Jsoup.parse(question.correct_answer).text());
            elements.put(Jsoup.parse(question.question).text(), answersList.toArray(new String[4]));
        }

        return elements;
    }
}
