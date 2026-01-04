

public class Game {

    private static final int BEST_OF_THREE_GAMES = 3;
    private static final int BEST_OF_FIVE_GAMES = 5;
    private static final int BEST_OF_SEVEN_GAMES = 7;
    private static final int BEST_OF_TEN_GAMES = 10;

    public Paddle playerPaddle;
    public Paddle aiPaddlePlayer;
    public Ball ball;


    private int playerScore = 0;
    private int computerScore = 0;
    private int numberOfGames = 0;



    private int centerY = (1300/2)-(150/2);

    private static final int MAX_SCORE = 3;
    private boolean isGameStarted = false;


    public Game() {
        //aiPaddlePlayer = new Paddle(0,325,20,150);
        aiPaddlePlayer = new Paddle(1300 - 20, 325, 20, 150);
        playerPaddle = new Paddle(0,centerY,20,150);
        ball = new Ball(650,650,10,3,3);

    }

    public void updateGameLoop(boolean upPressed,boolean downPressed) {
        if(upPressed == true) {
            playerPaddle.movePaddleUp();
        }else if(downPressed == true) {
            playerPaddle.movePaddleDown();
        }
    }

    public boolean checkCollisions(Paddle paddle) {
        double nearestPointX;
        double nearestPointY;
        if(ball.getBallXcoordinate() < paddle.getXcoordinate()) {
            nearestPointX = paddle.getXcoordinate();
        }else if(ball.getBallXcoordinate() > paddle.getXcoordinate() + paddle.getPaddleWidth()) {
            nearestPointX = paddle.getXcoordinate() + paddle.getPaddleWidth();
        }else {
            nearestPointX = ball.getBallXcoordinate();
        }

        if(ball.getBallYcoordinate() < paddle.getYcoordinate()) {
            nearestPointY = paddle.getYcoordinate();
        }else if(ball.getBallYcoordinate() > paddle.getYcoordinate() + paddle.getPaddleHeight()) {
            nearestPointY = paddle.getYcoordinate() + paddle.getPaddleHeight();
        }else {
            nearestPointY = ball.getBallYcoordinate();
        }
        double distanceX = ball.getBallXcoordinate() - nearestPointX;
        double distanceY = ball.getBallYcoordinate() - nearestPointY;
        double distance = Math.sqrt(distanceX * distanceX + distanceY * distanceY);
        return distance <= ball.getBallRadius();
    }

    public void updateAiPaddle(int windowHeight) {
        int newY;
        int paddleCenter = aiPaddlePlayer.getYcoordinate() + aiPaddlePlayer.getPaddleHeight() / 2;
        int deltaY = ball.getBallYcoordinate() - paddleCenter;
        int maxSpeed = 6;
        if(deltaY > maxSpeed) {
            newY = aiPaddlePlayer.getYcoordinate();
            newY += maxSpeed;
        }else if(deltaY < -maxSpeed) {
            newY = aiPaddlePlayer.getYcoordinate();
            newY -= maxSpeed;
        }else {
            newY = aiPaddlePlayer.getYcoordinate();
            newY += deltaY;
        }

        if (Math.random() < 0.3) {
            int currentY = aiPaddlePlayer.getYcoordinate();
            int offset = (int) ((Math.random() * 10) - 5);
            newY += offset;
        }
        aiPaddlePlayer.setYcoordinate(newY);
        aiPaddlePlayer.checkBounds(windowHeight);

    }

    public void checkScore() {
        if(playerScore >= MAX_SCORE || computerScore >= MAX_SCORE) {
            playerScore = 0;
            computerScore = 0;
            isGameStarted = false;
        }
    }

    public void resetGame() {
        computerScore = 0;
        playerScore = 0;
    }

    public void drawGame() {

    }

    public int getAiScore() {
        return this.computerScore;
    }

    public void setAiScore(int computerScore) {
        this.computerScore = computerScore;
    }

    public int getPlayerScore() {
        return this.playerScore;
    }

    public void setPlayerScore(int playerScore) {
        this.playerScore = playerScore;
    }

    public int getNumberOfGames() {
        return this.numberOfGames;
    }

    public void setNumberOfGames(int numberOfGames) {
        this.numberOfGames = numberOfGames;
    }





}