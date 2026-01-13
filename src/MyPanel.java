import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import javax.swing.JPanel;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
public class MyPanel extends JPanel implements Runnable,KeyListener,MouseListener {

    public Game myGame;
    public Ball myBall;
    public Paddle myPaddle;
    public Paddle myAiPaddle;
    private MainFrame mainFrame;
    private GameSound gameSound;
    private GameButton clickedButton;
    private Thread gameThread;
    public boolean upPressed;
    private boolean downPressed;
    private boolean isPaused;
    private boolean isRunning = false;

    private ButtonType buttonType;
    private EnabledButton enabledButton;

    private GameButton bestOfThreeGameButton = new GameButton(10, 10, 100, 45, "Best of 3", Color.RED, Color.BLACK, new Font("Arial", Font.BOLD, 15), 30, 35, ButtonType.SET_NUMBER_OF_GAMES, 3,EnabledButton.BUTTON_IS_ENABLED);
    private GameButton bestOfFiveGameButton = new GameButton(115, 10, 100, 45, "Best of 5", Color.RED, Color.BLACK, new Font("Arial", Font.BOLD, 15), 140, 35, ButtonType.SET_NUMBER_OF_GAMES, 5,EnabledButton.BUTTON_IS_ENABLED);
    private GameButton bestOfSevenGameButton = new GameButton(220, 10, 100, 45, "Best of 7", Color.RED, Color.BLACK, new Font("Arial", Font.BOLD, 15), 245, 35, ButtonType.SET_NUMBER_OF_GAMES, 7,EnabledButton.BUTTON_IS_ENABLED);
    private GameButton bestOfTenGameButton = new GameButton(325, 10, 100, 45, "Best of 10", Color.RED, Color.BLACK, new Font("Arial", Font.BOLD, 15), 340, 35, ButtonType.SET_NUMBER_OF_GAMES, 10,EnabledButton.BUTTON_IS_ENABLED);
    private GameButton resetGameButton = new GameButton(430, 10, 100, 45, "Reset Game", Color.RED, Color.BLACK, new Font("Arial", Font.BOLD, 15), 435, 35, ButtonType.RESET_GAME, 0,EnabledButton.BUTTON_IS_ENABLED);
    private GameButton pauseGameButton = new GameButton(1086, 10, 100, 45, "Pause Game", Color.RED, Color.BLACK, new Font("Arial", Font.BOLD, 15), 1090, 35, ButtonType.PAUSE_BUTTON, 0,EnabledButton.BUTTON_IS_ENABLED);
    private GameButton menuGameButton = new GameButton(985, 10, 100, 45, "Main Menu", Color.RED, Color.BLACK, new Font("Arial", Font.BOLD, 15), 1000, 35, ButtonType.MENU_BUTTON, 0,EnabledButton.BUTTON_IS_ENABLED);
    private GameButton startMainGame = new GameButton(1190,10,100,45,"Start Game",Color.RED,Color.BLACK,new Font("Arial",Font.BOLD,15),1210,35,ButtonType.START_MAIN_GAME,0,EnabledButton.BUTTON_IS_ENABLED);

    private GameButton[]gameButtons = {bestOfThreeGameButton,bestOfFiveGameButton,bestOfSevenGameButton,bestOfTenGameButton};
    private GameButton[]utilityButtons = {resetGameButton,pauseGameButton,menuGameButton,startMainGame};

    private static final int WINDOW_WIDTH = 1300;
    private static final int WINDOW_HEIGHT = 1300;

    private int posX;
    private int fps = 60;

    public MyPanel(MainFrame frame, Game game) {
        buttonType = ButtonType.UNKNOWN_TYPE;
        this.mainFrame = frame;
        this.myGame = game;
        this.myBall = game.ball;
        this.myPaddle = game.playerPaddle;
        this.myAiPaddle = game.aiPaddlePlayer;
        gameSound = new GameSound();
        this.setPreferredSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
        this.setBackground(Color.BLACK);

        this.addKeyListener(this);
        this.addMouseListener(this);
        this.setFocusable(true);
    }

    public void startGame() {
       /* gameThread = new Thread(this);
        gameThread.start();*/

    }

    @Override
    public void run() {
        double drawInterval = 1000000000 / fps;
        double nextDrawTime = System.nanoTime() + drawInterval;

        while (gameThread != null) {
            if (!isPaused) {
                myBall.updateBallPosition(WINDOW_HEIGHT);
                myGame.updateGameLoop(upPressed, downPressed);
                myGame.updateAiPaddle(WINDOW_HEIGHT);
                myPaddle.checkBounds(WINDOW_HEIGHT);
                myAiPaddle.checkBounds(WINDOW_HEIGHT);
                checkCollision(myPaddle);
                checkCollision(myAiPaddle);
            }
            repaint();
            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime = remainingTime / 1000000;
                if (remainingTime < 0) {
                    remainingTime = 0;
                }
                Thread.sleep((long) remainingTime);
                nextDrawTime += drawInterval;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void checkCollision(Paddle paddle) {
        if (myGame.checkCollisions(paddle)) {
            determineWhichPaddleWasHit(paddle);
        }
    }

    public void stopGame() {
        gameThread = null;
    }

    private void determineWhichPaddleWasHit(Paddle paddle) {
        int score1 = myGame.getPlayerScore();
        int newX;
        if (paddle.getXcoordinate() < WINDOW_WIDTH / 2) {
            newX = paddle.getXcoordinate() + paddle.getPaddleWidth() + myBall.getBallRadius();
            gameSound.playSound("SoundEffects/pong_collision.wav");
            System.out.println("PLAYER PADDLE HIT!");
            score1 += 1;
            myGame.setPlayerScore(score1);
            myGame.checkScore();
        } else {
            newX = paddle.getXcoordinate() - myBall.getBallRadius();
            gameSound.playSound("SoundEffects/aiballsound.wav");
            System.out.println("AI PADDLE HIT!");
        }
        myBall.setBallXcoordinate(newX);
        myBall.setVelocityX(-myBall.getVelocityX());
    }


    @Override
    public void paint(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2D = (Graphics2D) g;
        g2D.setColor(Color.WHITE);
        g2D.setFont(new Font("Arial", Font.BOLD, 20));
        g2D.drawString("Player Score: " + myGame.getPlayerScore(), 655, 25);

        g2D.setColor(Color.WHITE);
        g2D.setFont(new Font("Arial", Font.BOLD, 20));
        g2D.drawString("Computer Score:" + myGame.getAiScore(), 805, 25);

        g2D.setColor(Color.WHITE);
        g2D.setFont(new Font("Arial", Font.BOLD, 30));
        g2D.drawString("" + myGame.getNumberOfGames(), 540, 35);


        g2D.setColor(Color.RED);
        g2D.fillRect(WINDOW_WIDTH / 2 - 4, 0, 8, WINDOW_HEIGHT);
        g2D.fillRect(0, 60, WINDOW_WIDTH, 8);
        g2D.fillRect(0, WINDOW_HEIGHT - 8, WINDOW_WIDTH, 8);


        g2D.setColor(getPaddleAndBallColor());
        g2D.fillRect(myPaddle.getXcoordinate(), myPaddle.getYcoordinate(),
                myPaddle.getPaddleWidth(), myPaddle.getPaddleHeight());
        g2D.fillRect(WINDOW_WIDTH - myAiPaddle.getPaddleWidth(), myAiPaddle.getYcoordinate(),
                myAiPaddle.getPaddleWidth(), myAiPaddle.getPaddleHeight());


        int r = myBall.getBallRadius();
        g2D.fillOval(
                myBall.getBallXcoordinate() - r,
                myBall.getBallYcoordinate() - r,
                r * 2, r * 2
        );

        drawGameButtons(g2D,gameButtons);
        drawGameButtons(g2D,utilityButtons);
        setUpPause(g2D);
    }

    private void setUpPause(Graphics2D g2D){
        if(isGameActive()){
            g2D.setColor(Color.BLUE);
            g2D.setFont(new Font("Arial",Font.BOLD,50));
            g2D.drawString("GAME PAUSED!",500,500);
        }
    }

    private boolean isGameActive() {
        return isPaused;
    }

    private Color getPaddleAndBallColor() {
        return Color.WHITE;
    }

    private void drawGameButtons(Graphics2D g2D,GameButton arr[]){
        for(int i = 0; i < arr.length;i++){
            g2D.setColor(arr[i].getButtonColor());
            g2D.fillRect(arr[i].getButtonX(), arr[i].getButtonY(), arr[i].getButtonWidth(), arr[i].getButtonHeight());
            g2D.setFont(arr[i].getButtonTextFont());
            g2D.setColor(arr[i].getTextColor());
            g2D.drawString(arr[i].getButtonLabel(), arr[i].getButtonTextX(), arr[i].getButtonTextY());
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        switch (key) {
            case KeyEvent.VK_W:
                upPressed = true;
                System.out.println("Key Pressed up");
                break;

            case KeyEvent.VK_S:
                downPressed = true;
                System.out.println("KEY PRESSED DOWN");
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        switch (key) {
            case KeyEvent.VK_W:
                upPressed = false;
                System.out.println("Key Released");
                break;

            case KeyEvent.VK_S:
                downPressed = false;
                System.out.println("Key Released 2");
                break;
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        detectButtonClicked(e,gameButtons);
        detectButtonClicked(e,utilityButtons);
    }

    public void detectButtonClicked(MouseEvent e,GameButton arr[]){
        int clickY = e.getY();
        int clickX = e.getX();
        for(int i = 0; i < arr.length; i++){
            if(clickX >= arr[i].getButtonX() && clickX <= arr[i].getButtonX() + arr[i].getButtonWidth() && clickY >= arr[i].getButtonY() && clickY <= arr[i].getButtonY() + arr[i].getButtonHeight()){
                if(isButtonEnabled(arr[i])){
                    clickedButton = arr[i];
                    handleButtonClicked(arr[i].getButtonType(),arr[i].getNumberOfGames());
                }
            }
        }
    }

    private void disableButtons(){
        for(int i = 0; i < gameButtons.length; i++){
            if(gameButtons[i].getButtonType() == ButtonType.SET_NUMBER_OF_GAMES && clickedButton != gameButtons[i]){
                gameButtons[i].setEnabledButton(EnabledButton.BUTTON_IS_NOT_ENABLED);
                gameButtons[i].setButtonColor(Color.gray);
            }
        }
    }

    private boolean isButtonEnabled(GameButton button){
        return button.getEnabledButton(EnabledButton.BUTTON_IS_ENABLED) == EnabledButton.BUTTON_IS_ENABLED;
    }

    public void handleButtonClicked(ButtonType type, int numberOfGames) {
        switch (type) {
            case MENU_BUTTON:
                mainFrame.returnToMenu();
                break;

            case SET_NUMBER_OF_GAMES:
                setNumberOfGames(numberOfGames);
                disableButtons();
                break;

            case PAUSE_BUTTON:
                togglePauseButton();
                break;

            case RESET_GAME:
                resetGameButton();
                break;

            case START_MAIN_GAME:
                startMainGame();
                break;

            case UNKNOWN_TYPE:
                break;

            default:
                System.out.println("ERROR! SOMETHING WENT WRONG!");
                break;
        }
    }

    private void setNumberOfGames(int numberOfGames) {
        myGame.setNumberOfGames(numberOfGames);
        System.out.println(numberOfGames);
    }

    private void resetGameButton() {
        for(int i = 0; i < gameButtons.length; i++){
            if(!isButtonEnabled(gameButtons[i])){
                gameButtons[i].setEnabledButton(EnabledButton.BUTTON_IS_ENABLED);
                gameButtons[i].setButtonColor(Color.RED);
                myGame.setNumberOfGames(0);
            }
        }
    }

    public void startMainGame(){
        System.out.println("Hello from START GAME");
        gameThread = new Thread(this);
        gameThread.start();
    }


    private void togglePauseButton() {
        if (isPaused) {
            System.out.println("GAME UNPAUSED!");
            isPaused = false;
        } else {
            System.out.println("GAME PAUSED!");
            isPaused = true;
        }

    }





    //  Required by KeyListener/MouseListener interfaces; not needed in this implementation
    @Override
    public void keyTyped(KeyEvent e) {
        // TODO Auto-generated method stub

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


   /* public void detectButtonClicked(MouseEvent e){
        int clickY = e.getY();
        int clickX = e.getX();
        for(int i = 0; i < numberOfGameButton.length; i++){
            if (clickX >= numberOfGameButton[i].getButtonX() && clickX <= numberOfGameButton[i].getButtonX() + numberOfGameButton[i].getButtonWidth() && clickY >= numberOfGameButton[i].getButtonY() && clickY <= numberOfGameButton[i].getButtonY() + numberOfGameButton[i].getButtonHeight()) {
                if (isButtonEnabled(numberOfGameButton[i])) {
                    clickedButton = numberOfGameButton[i];
                    handleButtonClicked(numberOfGameButton[i].getButtonType(), numberOfGameButton[i].getNumberOfGames());
                    disableButtons();
                }
            }
        }
    }

    private void disableButtons(){
        for(int i = 0; i < numberOfGameButton.length;i++){
            if(numberOfGameButton[i].getButtonType() == ButtonType.SET_NUMBER_OF_GAMES && clickedButton != numberOfGameButton[i]){
                numberOfGameButton[i].setEnabledButton(EnabledButton.BUTTON_IS_NOT_ENABLED);
                numberOfGameButton[i].setButtonColor(Color.gray);
                System.out.println("hello");
            }
        }
    }

    private boolean isButtonEnabled(GameButton button){
       return button.getEnabledButton(EnabledButton.BUTTON_IS_ENABLED) == EnabledButton.BUTTON_IS_ENABLED;
    }*/

        /*private void drawNumberOfGamesButtons(Graphics2D g2D) {
        for (int i = 0; i < numberOfGameButton.length; i++) {
            g2D.setColor(numberOfGameButton[i].getButtonColor());
            g2D.fillRect(numberOfGameButton[i].getButtonX(), numberOfGameButton[i].getButtonY(), numberOfGameButton[i].getButtonWidth(), numberOfGameButton[i].getButtonHeight());
            g2D.setFont(numberOfGameButton[i].getButtonTextFont());
            g2D.setColor(numberOfGameButton[i].getTextColor());
            g2D.drawString(numberOfGameButton[i].getButtonLabel(), numberOfGameButton[i].getButtonTextX(), numberOfGameButton[i].getButtonTextY());
        }
    }*/