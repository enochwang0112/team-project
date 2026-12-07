package interface_adapters;

import java.awt.Color;
import java.awt.Font;

public abstract class DefaultViewstate {
    private static final Font DEFAULT_FONT =
            new Font("SansSerif", Font.BOLD, 13);
    private static final Color DEFAULT_BACKGROUND = new Color(45, 52, 54);
    private static final Color DEFAULT_INPUT_BACKGROUND =
            new Color(65, 75, 78);

    private Font font = DEFAULT_FONT;
    private Color background = DEFAULT_BACKGROUND;
    private Color inputBackground = DEFAULT_INPUT_BACKGROUND;
    private Color foreground = Color.WHITE;
    private Color successColor = Color.GREEN;
    private Color errorColor = Color.RED;
    private Color warningColor = Color.YELLOW;

    public void setFont(final Font font) {
        this.font = font;
    }

    public Font getFont() {
        return font;
    }

    public Color getBackground() {
        return background;
    }

    public void setBackground(final Color background) {
        this.background = background;
    }

    public Color getForeground() {
        return foreground;
    }

    public void setForeground(final Color foreground) {
        this.foreground = foreground;
    }

    public Color getWarningColor() {
        return warningColor;
    }

    public void setWarningColor(final Color warningColor) {
        this.warningColor = warningColor;
    }

    public Color getSuccessColor() {
        return successColor;
    }

    public void setSuccessColor(final Color successColor) {
        this.successColor = successColor;
    }

    public Color getErrorColor() {
        return errorColor;
    }

    public void setErrorColor(final Color errorColor) {
        this.errorColor = errorColor;
    }

    public Color getInputBackground() {
        return inputBackground;
    }

    public void setInputBackground(final Color inputBackground) {
        this.inputBackground = inputBackground;
    }
}
