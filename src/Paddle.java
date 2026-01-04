import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class Paddle {

    private int xCoordinate;
    private int yCoordinate;
    private int paddleWidth;
    private int paddleHeight;

    public Paddle(int xCoordinate,int yCoordinate,int paddleWidth,int paddleHeight) {
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
        this.paddleWidth = paddleWidth;
        this.paddleHeight = paddleHeight;
    }



    public void checkBounds(int windowHeight) {
        if(this.yCoordinate < 70) {
            this.yCoordinate = 70;
        }

        if(this.yCoordinate + paddleHeight > windowHeight) {
            this.yCoordinate = windowHeight - paddleHeight;
        }
    }

    public void movePaddleDown() {
        yCoordinate +=10;
    }

    public void movePaddleUp() {
        yCoordinate -=10;
    }

    public int getXcoordinate() {
        return this.xCoordinate;
    }

    public int getYcoordinate() {
        return this.yCoordinate;
    }

    public void setYcoordinate(int yCoordinate) {
        this.yCoordinate = yCoordinate;
    }

    public int getPaddleWidth() {
        return this.paddleWidth;
    }

    public int getPaddleHeight() {
        return this.paddleHeight;
    }



}

