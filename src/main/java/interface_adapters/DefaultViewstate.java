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

    public final void setFont(final Font font) {
        this.font = font;
    }

    public final Font getFont() {
        return font;
    }

    /**
     * Returns the background color. Subclasses that keep their own background
     * color may override this, and must override {@link #setBackground} too.
     *
     * @return the background color
     */
    public Color getBackground() {
        return background;
    }

    /**
     * Sets the background color. Subclasses that keep their own background
     * color may override this, and must override {@link #getBackground} too.
     *
     * @param background the new background color
     */
    public void setBackground(final Color background) {
        this.background = background;
    }

    public final Color getForeground() {
        return foreground;
    }

    public final void setForeground(final Color foreground) {
        this.foreground = foreground;
    }

    public final Color getWarningColor() {
        return warningColor;
    }

    public final void setWarningColor(final Color warningColor) {
        this.warningColor = warningColor;
    }

    public final Color getSuccessColor() {
        return successColor;
    }

    public final void setSuccessColor(final Color successColor) {
        this.successColor = successColor;
    }

    public final Color getErrorColor() {
        return errorColor;
    }

    public final void setErrorColor(final Color errorColor) {
        this.errorColor = errorColor;
    }

    public final Color getInputBackground() {
        return inputBackground;
    }

    public final void setInputBackground(final Color inputBackground) {
        this.inputBackground = inputBackground;
    }
}
