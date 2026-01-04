public class Ball {
    private int xCoordinate;
    private int yCoordinate;
    private int radius;
    private int velocityY;
    private int velocityX;

    public Ball(int xCoordinate,int yCoordinate,int radius,int velocityY,int velocityX){
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
        this.radius = radius;
        this.velocityY = velocityY;
        this.velocityX = velocityX;
    }

    public void updateBallPosition(int windowHeight) {
        if (this.yCoordinate + this.radius > windowHeight) {
            this.yCoordinate = windowHeight - this.radius;
            this.velocityY = -this.velocityY;
        }
        if (this.yCoordinate - this.radius < 70) {
            this.yCoordinate = 70 + this.radius;
            this.velocityY = -this.velocityY;
        }

        this.xCoordinate += this.velocityX;
        this.yCoordinate += this.velocityY;
    }

    public int getBallXcoordinate() {
        return this.xCoordinate;
    }

    public void setBallXcoordinate(int xCoordinate) {
        this.xCoordinate = xCoordinate;
    }

    public int getBallYcoordinate() {
        return this.yCoordinate;
    }

    public void setBallYcoordinate(int yCoordinate) {
        this.yCoordinate = yCoordinate;
    }

    public int getBallRadius() {
        return this.radius;
    }

    public int getVelocityY() {
        return this.velocityY;
    }

    public int getVelocityX() {
        return this.velocityX;
    }

    public void setVelocityX(int velocityX) {
        this.velocityX = velocityX;
    }

    public void setVelocityY(int velocityY) {
        this.velocityY = velocityY;
    }


}
