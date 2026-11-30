import java.util.ArrayList;

public class Question{

    private String q;
    ArrayList<String> a = new ArrayList<>();

    public Question(String q, String a1, String a2, String a3, String a4){
        this.q = q;
        a.add(a1); a.add(a2); a.add(a3); a.add(a4);
    }
}