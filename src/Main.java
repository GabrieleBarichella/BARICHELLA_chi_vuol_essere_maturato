import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc  = new Scanner(System.in);
        ApiClient api = new ApiClient();

        System.out.println("Insert the number of questions desired:");
        int amount = sc.nextInt();

        api.fetchQuestions(amount, "hard", "multiple");
    }
}
