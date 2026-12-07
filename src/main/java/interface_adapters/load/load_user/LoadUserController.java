package interface_adapters.load.load_user;

import usecases.load_user.LoadUserInputBoundary;
import usecases.load_user.LoadUserInputData;

public final class LoadUserController {
    private final LoadUserInputBoundary loadUserInteractor;

    public LoadUserController(final LoadUserInputBoundary loadUserInteractor) {
        this.loadUserInteractor = loadUserInteractor;
    }

    public void accept(final String username) {
        loadUserInteractor.execute(new LoadUserInputData(username));
    }
}
