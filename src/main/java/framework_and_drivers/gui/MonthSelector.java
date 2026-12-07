package framework_and_drivers.gui;

import interface_adapters.load.month_list.MonthListController;
import interface_adapters.load.month_list.MonthListViewModel;
import interface_adapters.load.month_list.MonthListViewModelListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Component;

public class MonthSelector extends JPanel
        implements MonthListViewModelListener {
    private static final int PADDING_VERTICAL = 20;
    private static final int PADDING_HORIZONTAL = 15;
    private static final int LABEL_GAP = 8;

    private MonthListController controller;
    private final MonthListViewModel viewModel;
    private final JComboBox<String> monthSelector;

    /**
     * Constructs a selector bound to the given view model with a month label
     * and month selector.
     * @param viewModel view model providing the list of months
     */
    public MonthSelector(final MonthListViewModel viewModel) {
        this.viewModel = viewModel;
        this.controller = null;
        viewModel.addListener(this);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(viewModel.getState().getBackground());
        setForeground(viewModel.getState().getForeground());

        setBorder(BorderFactory
                .createEmptyBorder(PADDING_VERTICAL, PADDING_HORIZONTAL,
                PADDING_VERTICAL, PADDING_HORIZONTAL));

        JLabel monthInfo = new JLabel(viewModel.getState().getMonthInfoText());
        monthInfo.setForeground(viewModel.getState().getForeground());
        monthInfo.setFont(viewModel.getState().getFont());
        monthInfo.setAlignmentX(Component.LEFT_ALIGNMENT);

        monthSelector = new JComboBox<>();
        monthSelector.setPreferredSize(viewModel.getState().getSize());
        monthSelector.setMaximumSize(viewModel.getState().getSize());
        monthSelector.setAlignmentX(Component.LEFT_ALIGNMENT);

        monthSelector.addActionListener(e -> {
            String selectedMonth = (String) monthSelector.getSelectedItem();
            if (selectedMonth != null) {
                controller.accept(selectedMonth);
            }
        });

        add(monthInfo);
        add(Box.createVerticalStrut(LABEL_GAP));
        add(monthSelector);
    }
    /**
     * Sets the controller that can handle a month selection.
     * @param controller the controller used when a month is selected
     */
    public void setController(final MonthListController controller) {
        this.controller = controller;
    }

    /**
     * Refreshes the panel when there is a change in the month list view model.
     */
    @Override
    public void monthListChanged() {
        monthSelector
                .setModel(new DefaultComboBoxModel<>(
                viewModel.getState().getMonths()));
    }
}
