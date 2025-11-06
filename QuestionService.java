import java.util.Scanner;

public class QuestionService {
    Question[] questions = new Question[5];
    String userAnswer[] = new String[5];

    QuestionService() {
        questions[0] = new Question(1, "What is the capital of France?", "Berlin", "Madrid", "Paris", "Rome", "Paris");
        questions[1] = new Question(2, "Which planet is known as the Red Planet?", "Earth", "Mars", "Jupiter", "Saturn",
                "Mars");
        questions[2] = new Question(3, "Who wrote 'To Kill a Mockingbird'?", "Harper Lee", "Mark Twain",
                "Ernest Hemingway", "F. Scott Fitzgerald", "Harper Lee");
        questions[3] = new Question(4, "What is the largest ocean on Earth?", "Atlantic Ocean", "Indian Ocean",
                "Arctic Ocean", "Pacific Ocean", "Pacific Ocean");
        questions[4] = new Question(5, "What is the chemical symbol for gold?", "Au", "Ag", "Fe", "Pb", "Au");

    }

    public void playQuiz() {
        int i = 0;
        for (Question q : questions) {
            System.out.println(q.getId() + ". " + q.getQuestion());
            System.out.println("Options:");
            System.out.println("1) " + q.getOpt1());
            System.out.println("2) " + q.getOpt2());
            System.out.println("3) " + q.getOpt3());
            System.out.println("4) " + q.getOpt4());
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter your answer: ");
            userAnswer[i] = scanner.nextLine();
            i++;

        }
        for (String s : userAnswer) {
            System.out.println(s);
        }

    }

    public void printScore() {
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            if (userAnswer[i].equalsIgnoreCase(questions[i].getAnswer())) {
                score++;
            }
        }
        System.out.println("Your score is: " + score + " out of " + questions.length);
    }

}
