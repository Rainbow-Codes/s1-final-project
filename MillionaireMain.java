import javax.swing.SwingUtilities;
import java.util.ArrayList;

public class MillionaireMain {

    int points = 100000;

    private static ArrayList<Question> makeQuestions() {
        ArrayList<Question> questions = new ArrayList<>();

        Question q = new Question("Are ya ready?", "Yes!", "No!", "Maybe?", "Perhaps?");
        q.setAnswer("Yes!");
        Question q1 = new Question("Which planet is the largest?", "Earth", "Mars", "Jupiter", "Saturn");
        q1.setAnswer("Jupiter");

        Question q2 = new Question("Which planet is known as the Red Planet?", "Mars", "Venus", "Neptune", "Mercury");
        q2.setAnswer("Mars");

        Question q3 = new Question("How many continents are there?", "5", "6", "7", "8");
        q3.setAnswer("7");

        Question q4 = new Question("What is the largest ocean?", "Atlantic", "Indian", "Pacific", "Arctic");
        q4.setAnswer("Pacific");

        Question q5 = new Question("Who wrote Hamlet?", "Charles Dickens", "William Shakespeare", "Mark Twain",
                "Jane Austen");
        q5.setAnswer("William Shakespeare");

        Question q6 = new Question("How many bones are in an adult human body?", "186", "206", "226", "246");
        q6.setAnswer("206");

        Question q7 = new Question("What does H2O represent?", "Salt", "Oxygen", "Hydrogen", "Water");
        q7.setAnswer("Water");

        Question q8 = new Question("What is the fastest land animal?", "Lion", "Cheetah", "Horse", "Gazelle");
        q8.setAnswer("Cheetah");

        Question q9 = new Question("What is the capital of Australia?", "Sydney", "Melbourne", "Canberra", "Perth");
        q9.setAnswer("Canberra");
        questions.add(q);
        questions.add(q1);
        questions.add(q2);
        questions.add(q3);
        questions.add(q4);
        questions.add(q5);
        questions.add(q6);
        questions.add(q7);
        questions.add(q8);
        questions.add(q9);
        return questions;
    }

    public static void waitTime(int secs) {
        try {
            Thread.sleep(secs * 1000); // Seconds
        } catch (Exception e) {

        }
    }

    public void startGame(Stage stage) {
        stage.hideButton();
        ArrayList<Question> questions = makeQuestions();
        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            int choice = stage.showQuestion(question, i + 1);

            if (choice == -1) { // player closed the dialog
                System.out.println("DialogueClosed");
                stage.setTitleTxt("Who Wants to be a Millionaire!");
                stage.setSubTitleTxt(
                        "<html>You closed the dialogue <br> You must restart the game from the beginning<br>Sorry!</html>");
                i = 0;
                return;
            }
            ;
            if (!question.check(choice)) {
                stage.setTitleTxt("Womp Womp");
                stage.setSubTitleTxt(
                        "<html>Game over, ya lost, sorry bud.</html>");
                System.out.println("GameOver");
                return;
            }
            if (i != 0)
                points += 100000;
            stage.setTitleTxt("You're " + (i + 1) + " questions in!");
            stage.setSubTitleTxt(
                    "<html>Your current cash: " + points + "</html>");
            waitTime(2);
            if (points >= 1000000) {
                stage.setTitleTxt("Congrats Millionaire!");
                stage.setSubTitleTxt(
                        "<html>YOUR BALANCE: L£ 1 MILLION <br><br><br><i>(~$11.53)</i></html>");
                waitTime(1);

            }
        }
    }

    public static void main(String Args[]) {
        MillionaireMain game = new MillionaireMain();
        Stage stage = new Stage();
        SwingUtilities.invokeLater(() -> {
            stage.setBckgrd("WWTBAMStage.jpeg");
            stage.playMedia("intro.gif");
            stage.setVisible(true);
            new javax.swing.Timer(20_000, e -> stage.standardOp()).start();
            stage.setTitleTxt("Welcome to Who Wants to be a Millionaire!");
            stage.setSubTitleTxt(
                    "<html>Here's the rules:<br>There are 10 questions<br>Each Question raises the money value<br>Answer all 10 correctly and win<br><b>1 MILLION LEBANESE POUNDS!!!</b><br>Dont worry, if you fail a question<br>you will not go away with nothing<br>there are checkpoints which will save you<br>but only if you reach them!</html>");
        });
        stage.setStartAction(() -> game.startGame(stage));
    }
}
