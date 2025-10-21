import com.google.gson.Gson;
import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.jsoup.Jsoup;

public class ApiClient {
    private final HttpClient client = HttpClient.newHttpClient();

    public String fetchQuestions(int amount, String difficulty, String type) {
        //String url = "https://opentdb.com/api.php?amount=" + amount + "&difficulty=" + difficulty + "&type=" + type;
        String url = "https://opentdb.com/api.php?amount=" + amount + "&category=31&difficulty=" + difficulty + "&type=" + type;

        HttpRequest request = HttpRequest.newBuilder()
                .header("Content-Type", "application/json")
                .uri(java.net.URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response;
        try{ response = client.send(request, HttpResponse.BodyHandlers.ofString()); }
        catch (IOException | InterruptedException e) { return "Error:" +  e.getMessage(); }

        Gson gson = new Gson();
        ApiResponse apiResponse = gson.fromJson(response.body(), ApiResponse.class);

        if(apiResponse.response_code != 0) {
            System.out.println("Error: " + apiResponse.response_code);
            return "";
        }

        StringBuilder questions = new StringBuilder();
        for (ApiQuestions question : apiResponse.results)
            questions.append(Jsoup.parse(question.question).text()).append("§");

        return questions.toString();
    }
}
