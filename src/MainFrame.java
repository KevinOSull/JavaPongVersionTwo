
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
public class MainFrame extends JFrame {
    private MenuPanel mPanel;
    private MyPanel gamePanel;

    public MainFrame() {
        mPanel = new MenuPanel(this);
        this.add(mPanel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    public void start(){
        this.remove(mPanel);
        Game game = new Game();
        gamePanel = new MyPanel(this,game);
        this.add(gamePanel);
        this.revalidate();
        this.repaint();
        SwingUtilities.invokeLater(() -> {
            gamePanel.requestFocusInWindow();
        });
    }

    public void startGame() {
        gamePanel.startMainGame();
    }

    public void returnToMenu() {
        this.remove(gamePanel);
        mPanel = new MenuPanel(this);
        this.add(mPanel);
        this.revalidate();
        this.repaint();
        gamePanel.stopGame();
    }

    public void exitGame() {
        if(gamePanel != null) {
            gamePanel.stopGame();
        }
        dispose();
    }
}