import javax.swing.SwingUtilities;
import java.util.ArrayList;

public class MillionaireMain {

    private static ArrayList<Question> makeQuestions() {
        ArrayList<Question> questions = new ArrayList<>();

        Question q = new Question("What is the best dog?", "a", "b", "c", "d");
        q.setAnswer("c");
        questions.add(q);

        return questions;
    }

    public static void waitTime(int secs) {
        try {
            Thread.sleep(secs * 1000); // Seconds
        } catch (Exception e) {

        }
    }

    public void startGame(Stage stage) {
        ArrayList<Question> questions = makeQuestions();
        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            int choice = stage.showQuestion(question, i + 1);

            if (choice == -1) { // player closed the dialog
                System.out.println("DialogueClosed");
                return;
            }
            if (!question.check(choice)) {
                System.out.println("GameOver");
                return;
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
