public class Main {
    public static void main(String[] args) {
        ApiClient api = new ApiClient();
        System.out.println(api.fetchQuestions(15, "hard", "multiple"));

    }
}
