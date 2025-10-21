import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ApiClient api = new ApiClient();

        int points = 0;
        int amount = getAmount();
        String difficulty = getDifficulty();

        HashMap<String, String[]> elements = api.fetchQuestions(amount, difficulty, "multiple");

        for (Map.Entry<String, String[]> entry : elements.entrySet()) {
            String current_question = entry.getKey();
            String correct_answer = entry.getValue()[3];

            List<String> answersList = new ArrayList<>(Arrays.asList(entry.getValue()));
            Collections.shuffle(answersList);
            int correct_answer_index = answersList.indexOf(correct_answer);

            System.out.println("\n" + current_question);
            for (int i = 0; i < answersList.size(); i++) {
                System.out.println((i + 1) + ") " + answersList.get(i));
            }

            System.out.print("Your answer: ");
            int user_answer = Integer.parseInt(sc.nextLine());

            if (user_answer - 1 ==  correct_answer_index) {
                points++;
                System.out.println("Correct!");
            } else {
                System.out.println("Wrong! Correct answer: " + correct_answer);
            }
        }

        System.out.println("Correct Answers:" + ((float) points / amount) * 100 + "%");
    }

    public static int getAmount() {
        System.out.println("Insert the number of questions desired:");
        return Integer.parseInt(sc.nextLine());
    }

    public static String getDifficulty() {
        System.out.println("Insert the difficulty of questions desired:");
        return sc.nextLine();
    }
}
