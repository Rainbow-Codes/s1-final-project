import java.awt.*;
import javax.swing.*;

public class Stage extends JFrame {

    private final JButton startButton = new JButton("<html><b>Click here to START!</b></html>");
    private Image backgroundImage;
    private int width = 1200;
    private int height = 800;
    private final JPanel regularScreen = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    };
    private final JLabel titleText = new JLabel();
    private final JLabel screenText = new JLabel();

    public Stage() {
        setTitle("Main Stage");
        setSize(width, height);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(regularScreen);
        setVisible(true);
        regularScreen.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 1;
        titleText.setForeground(Color.WHITE);
        titleText.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 32));
        titleText.setOpaque(false);
        regularScreen.add(titleText, c);
        titleText.setText("");
        titleText.setOpaque(true);
        titleText.setBackground(new Color(0, 0, 0, 170)); // semi-transparent black
        titleText.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2, true),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        c.gridx = 0;
        c.gridy = 1;
        c.gridwidth = 1;
        c.insets = new Insets(12, 12, 12, 12);
        screenText.setForeground(Color.WHITE);
        screenText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
        screenText.setOpaque(false);
        regularScreen.add(screenText, c);
        screenText.setText("");
        screenText.setOpaque(true);
        screenText.setBackground(new Color(0, 0, 0, 140)); // semi-transparent black
        screenText.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.black, 2, true),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));

        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridy = 2;
        startButton.setForeground(Color.WHITE);
        startButton.setOpaque(true);
        startButton.setContentAreaFilled(true);
        startButton.setBackground(new Color(0, 0, 0, 170)); // semi-transparent black
        startButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2, true),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        regularScreen.add(startButton, c);

    }

    public void paint(Graphics g) {
        super.paint(g);
    }

    public int showQuestion(Question q, int num) {
        JDialog dialog = new JDialog(this, "Question " + num, true);
        dialog.setSize(700, 350);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(0, 0, 0, 220));
        panel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2, true));

        JLabel prompt = new JLabel(
                "<html><div style='width:"+this.WIDTH+"px;text-align:center'>" +
                        "<b>Question " + num + "</b><br><br>" +
                        q.getText() +
                        "</div></html>");
        prompt.setForeground(Color.WHITE);
        prompt.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        prompt.setHorizontalAlignment(SwingConstants.CENTER-(prompt.WIDTH/2));
        prompt.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(prompt, BorderLayout.CENTER);

        JPanel answersPanel = new JPanel(new GridLayout(2, 2, 12, 12));
        answersPanel.setOpaque(false);
        answersPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        final int[] selectedAnswer = { -1 };

        for (int i = 0; i < q.getAnswers().size(); i++) {
            int answerIndex = i;
            JButton answer = new JButton(
                    "<html><b>" + q.getAnswers().get(i) + "</b></html>");
            answer.setForeground(Color.WHITE);
            answer.setBackground(new Color(15, 15, 15));
            answer.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.WHITE, 2, true),
                    BorderFactory.createEmptyBorder(12, 12, 12, 12)));
            answer.setFocusPainted(false);

            answer.addActionListener(e -> {
                selectedAnswer[0] = answerIndex;
                dialog.dispose();
            });
            answersPanel.add(answer);
        }

        panel.add(answersPanel, BorderLayout.SOUTH);
        dialog.add(panel);
        dialog.setVisible(true);

        return selectedAnswer[0];
    }

    public void playMedia(String filePath) {
        ImageIcon gif = new ImageIcon(filePath);

        JPanel video = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(gif.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        setContentPane(video);
        revalidate();
        repaint();
    }

    public void standardOp() {
        setContentPane(regularScreen);
        revalidate();
        repaint();
    }

    public void setTitleTxt(String text) {
        titleText.setText(text);
    }

    public void setBckgrd(String filePath) {
        backgroundImage = new ImageIcon(filePath).getImage();
        regularScreen.repaint();
    }

    public void setSubTitleTxt(String text) {
        screenText.setText(text);
    }

    public void setStartAction(Runnable action) {
        startButton.addActionListener(e -> action.run());
    }

    public void hideButton() {
        startButton.setVisible(false);
    }
}
