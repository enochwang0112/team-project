package usecases.load_month_list;

public final class LoadMonthListInteractor
        implements LoadMonthListInputBoundary {
    private final LoadMonthListOutputBoundary presenter;

    public LoadMonthListInteractor(
            final LoadMonthListOutputBoundary presenter) {
        this.presenter = presenter;
    }

    @Override
    public void execute(final LoadMonthListInputData inputData) {
        if (!inputData.isForceFail()) {
            presenter.setMonthList(
                    new LoadMonthListOutputData(inputData.getMonthList(),
                    true));
        } else {
            presenter.setMonthList(
                    new LoadMonthListOutputData(inputData.getMonthList(),
                    false));
        }
    }
}
