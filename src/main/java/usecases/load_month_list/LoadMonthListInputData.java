package usecases.load_month_list;

import java.util.ArrayList;

public final class LoadMonthListInputData {
    private final ArrayList<String> monthList;
    private final boolean forceFail;

    public  LoadMonthListInputData(final ArrayList<String> monthList) {
        this.monthList = monthList;
        this.forceFail = false;
    }

    public LoadMonthListInputData(final boolean forceFail) {
        this.monthList = new ArrayList<>();
        this.forceFail = forceFail;
    }

    public ArrayList<String> getMonthList() {
        return monthList;
    }

    public boolean isForceFail() {
        return forceFail;
    }
}
