package interface_adapters.game_eval;

public final class GameEvalState {
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 620;

    private double eval;
    private int width = DEFAULT_WIDTH;
    private int height = DEFAULT_HEIGHT;
    // height = squareSize*8+2*playerCard+2*(2*vgap)
    // width = height/30
    // vgap = 5 unless otherwise set in playercard

    public GameEvalState(final double eval) {
        this.eval = eval;
    }

    public double getEval() {
        return eval;
    }

    public void setEval(final double eval) {
        this.eval = eval;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(final int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(final int height) {
        this.height = height;
    }
}
