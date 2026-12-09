import java.util.ArrayList;

public class Question{

    private String q;
    ArrayList<String> a = new ArrayList<>();
    private int indexOfAns;

    public Question(String q, String a1, String a2, String a3, String a4){
        this.q = q;
        a.add(a1); a.add(a2); a.add(a3); a.add(a4);
    }

    public void setAnswer(String correctAns){
        indexOfAns = a.indexOf(correctAns);
    }

    public boolean check(int choice){
        return choice == indexOfAns;
    }

    public String getText() {
        return q;
    }

    public ArrayList<String> getAnswers() {
        return new ArrayList<>(a);
    }
}