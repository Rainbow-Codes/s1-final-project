import javax.swing.SwingUtilities;

public class MillionaireMain {
    
    public static void waitTime(int secs){
        try {
            Thread.sleep(secs*1000); // Seconds
             } catch (Exception e) {

        }
    }



    public static void main(String Args[]){
        SwingUtilities.invokeLater(() -> {
        Stage stage = new Stage();
        stage.setBckgrd("WWTBAMStage.jpeg");
        stage.playMedia("intro.gif"); 
        stage.setVisible(true);
        new javax.swing.Timer(20_000, e -> stage.standardOp()).start();
    });
}
}
