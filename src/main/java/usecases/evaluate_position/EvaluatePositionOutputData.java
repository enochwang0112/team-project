package usecases.evaluate_position;

public final class EvaluatePositionOutputData {
    private double evaluation;
    private boolean success;

    public EvaluatePositionOutputData(final double evaluation,
            final boolean success) {
        this.evaluation = evaluation;
        this.success = success;
    }

    public double getEvaluation() {
        return evaluation;
    }

    public boolean isSuccess() {
        return success;
    }
}
