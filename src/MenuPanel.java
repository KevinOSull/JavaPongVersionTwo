import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class MenuPanel extends JPanel implements MouseListener{

    private static final int MAIN_MENU_WINDOW_WIDTH = 1300;
    private static final int MAIN_MENU_WINDOW_HEIGHT = 1300;
    public MainFrame frame;

    private ButtonType buttonType;
    private GameButton mainMenuButton = new GameButton(400,600,350,100,"Start Game",Color.WHITE,Color.BLACK,new Font("Arial",Font.BOLD,30),510,660,ButtonType.START_GAME,0,EnabledButton.BUTTON_IS_ENABLED);
    private GameButton exitMenuButton = new GameButton(400,750,350,100,"Exit Game",Color.WHITE,Color.BLACK,new Font("Arial",Font.BOLD,30),500,810,ButtonType.EXIT_GAME,0,EnabledButton.BUTTON_IS_ENABLED);
    private GameButton[] mainMenuButtons = {mainMenuButton,exitMenuButton};

    public MenuPanel(MainFrame frame) {
        this.frame = frame;
        this.setPreferredSize(new Dimension(MAIN_MENU_WINDOW_WIDTH,MAIN_MENU_WINDOW_HEIGHT));
        this.setBackground(Color.BLACK);
        this.addMouseListener(this);
        frame.setResizable(false);

    }


    public void paint(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2D = (Graphics2D) g;
        drawMainMenuButtons(g2D);
    }

    private void drawMainMenuButtons(Graphics2D g2D) {
        for(int i = 0; i < mainMenuButtons.length; i++) {
            g2D.setColor(mainMenuButtons[i].getButtonColor());
            g2D.fillRect(mainMenuButtons[i].getButtonX(),mainMenuButtons[i].getButtonY(),mainMenuButtons[i].getButtonWidth(),mainMenuButtons[i].getButtonHeight());
            g2D.setFont(mainMenuButtons[i].getButtonTextFont());
            g2D.setColor(mainMenuButtons[i].getTextColor());
            g2D.drawString(mainMenuButtons[i].getButtonLabel(),mainMenuButtons[i].getButtonTextX(),mainMenuButtons[i].getButtonTextY());
        }
    }

    public void mouseClicked(MouseEvent e) {
        buttonClickDetection(e);
    }

    private void buttonClickDetection(MouseEvent e) {
        int clickX = e.getX();
        int clickY = e.getY();
        for(int i = 0; i < mainMenuButtons.length; i++) {
            if(clickX >= mainMenuButtons[i].getButtonX() && clickX <= mainMenuButtons[i].getButtonX() + mainMenuButtons[i].getButtonWidth() && clickY >= mainMenuButtons[i].getButtonY() && clickY <= mainMenuButtons[i].getButtonY() + mainMenuButtons[i].getButtonHeight()) {
                handleButtonClicked(mainMenuButtons[i].getButtonType());
            }
        }
    }

    private void handleButtonClicked(ButtonType type) {
        switch(type) {
            case START_GAME:
                frame.start();
                break;

            case START_MAIN_GAME:
                frame.startGame();

            case EXIT_GAME:
                frame.exitGame();
                break;

            case UNKNOWN_TYPE:
                break;

            default:
                System.out.println("ERROR! SOMETHING WENT WRONG!");
                break;
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub

    }


    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub

    }


    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub

    }


    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

    }

}
