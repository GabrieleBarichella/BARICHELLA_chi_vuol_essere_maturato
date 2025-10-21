import java.util.Scanner;

public class Main {

    static Scanner sc  = new Scanner(System.in);

    public static void main(String[] args) {
        ApiClient api = new ApiClient();

        int amount = getAmount();
        String difficulty = getDifficulty();

        String questions = api.fetchQuestions(amount, difficulty, "multiple");
        System.out.println(questions);
    }

    public static int getAmount() {
        System.out.println("Insert the number of questions desired:");
        return sc.nextInt();
    }

    public static String getDifficulty() {
        System.out.println("Insert the difficulty of questions desired:");
        return sc.nextLine();
    }
}
