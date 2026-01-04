import java.awt.*;
import java.awt.Font;
public class GameButton {

    private int buttonY;
    private int buttonX;
    private int buttonWidth;
    private int buttonHeight;
    private String buttonLabel;
    private Color buttonColor;
    private Color textColor;
    private Font buttonTextFont;
    private int buttonTextX;
    private int buttonTextY;
    private ButtonType buttonType;
    private int numberOfGames;
    private EnabledButton enabledButton;

    public GameButton(int buttonX, int buttonY, int buttonWidth, int buttonHeight, String buttonLabel, Color buttonColor, Color textColor, Font buttonTextFont, int buttonTextX, int buttonTextY, ButtonType buttonType, int numberOfGames,EnabledButton enabledButton) {
        this.buttonX = buttonX;
        this.buttonY = buttonY;
        this.buttonWidth = buttonWidth;
        this.buttonHeight = buttonHeight;
        this.buttonLabel = buttonLabel;
        this.buttonColor = buttonColor;
        this.textColor = textColor;
        this.buttonTextFont = buttonTextFont;
        this.buttonTextX = buttonTextX;
        this.buttonTextY = buttonTextY;
        this.buttonType = buttonType;
        this.numberOfGames = numberOfGames;
        this.enabledButton = enabledButton;
    }

    public int getButtonY() {
        return this.buttonY;
    }

    public int getButtonX() {
        return this.buttonX;
    }

    public int getButtonWidth() {
        return this.buttonWidth;
    }

    public int getButtonHeight() {
        return this.buttonHeight;
    }

    public String getButtonLabel() {
        return this.buttonLabel;
    }

    public Color getButtonColor() {
        return this.buttonColor;
    }

    public Color getTextColor() {
        return this.textColor;
    }

    public Font getButtonTextFont() {
        return this.buttonTextFont;
    }

    public int getButtonTextX() {
        return this.buttonTextX;
    }

    public int getButtonTextY() {
        return this.buttonTextY;
    }

    public ButtonType getButtonType() {
        return this.buttonType;
    }

    public void setButtonColor(Color buttonColor){
        this.buttonColor = buttonColor;
    }

    public void setButtonType(ButtonType buttonType) {
        this.buttonType = buttonType;
    }

    public void setNumberOfGames(int numberOfGames) {
        this.numberOfGames = numberOfGames;
    }

    public int getNumberOfGames() {
        return this.numberOfGames;
    }

    public void setEnabledButton(EnabledButton enabledButton){
        this.enabledButton = enabledButton;
    }

    public EnabledButton getEnabledButton(EnabledButton enabledButton){
        return this.enabledButton;
    }

}
