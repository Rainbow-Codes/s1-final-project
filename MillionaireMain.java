import javax.swing.SwingUtilities;

public class MillionaireMain {
    




    public static void main(String Args[]){
        SwingUtilities.invokeLater(() -> {
        Stage stage = new Stage();
        stage.playVideo("intro.gif"); // Put intro.gif in the working directory
        stage.setVisible(true);
    });
    }

}
