package framework_and_drivers.gui;

import interface_adapters.load.load_user.LoadUserController;
import interface_adapters.load.load_user.LoadUserViewModel;
import interface_adapters.load.load_user.LoadUserViewModelListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;

public final class UserLoader extends JPanel
        implements LoadUserViewModelListener {
    private static final int INPUT_HEIGHT = 32;
    private static final int INPUT_WIDTH = 200;
    private static final int BUTTON_HEIGHT = 35;
    private static final int INPUT_PADDING_VERTICAL = 5;
    private static final int INPUT_PADDING_HORIZONTAL = 8;
    private static final int LABEL_GAP = 8;
    private static final int BUTTON_GAP = 10;
    private static final Color INPUT_BORDER_COLOR = new Color(90, 100, 103);

    private final JLabel message;
    private final JTextField userInput;
    private final LoadUserViewModel viewModel;
    private LoadUserController controller;

    public UserLoader(final LoadUserViewModel viewModel) {
        this.viewModel = viewModel;
        this.controller = null;
        viewModel.addListener(this);

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(viewModel.getState().getBackground());

        JLabel usernameInfo =
                new JLabel(viewModel.getState().getUsernameInfo());
        usernameInfo.setAlignmentX(Component.LEFT_ALIGNMENT);
        usernameInfo.setFont(viewModel.getState().getFont());
        usernameInfo.setForeground(viewModel.getState().getForeground());

        // Username input bar
        userInput = new JTextField();
        userInput.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, INPUT_HEIGHT));
        userInput.setPreferredSize(new Dimension(INPUT_WIDTH, INPUT_HEIGHT));
        userInput.setBackground(viewModel.getState().getInputBackground());
        userInput.setForeground(viewModel.getState().getForeground());
        userInput.setCaretColor(viewModel.getState().getForeground());
        userInput.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(INPUT_BORDER_COLOR),
                BorderFactory.createEmptyBorder(INPUT_PADDING_VERTICAL,
                        INPUT_PADDING_HORIZONTAL, INPUT_PADDING_VERTICAL,
                        INPUT_PADDING_HORIZONTAL)
        ));
        userInput.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Says whether the games were loaded from disk or downloaded and saved
        message = new JLabel(" ");
        message.setForeground(viewModel.getState().getSuccessColor());
        message.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton enterUser =
                new JButton(viewModel.getState().getLoadButtonText());
        enterUser.setAlignmentX(Component.LEFT_ALIGNMENT);
        enterUser.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, BUTTON_HEIGHT));

        add(usernameInfo);
        add(Box.createVerticalStrut(LABEL_GAP));
        add(userInput);
        add(Box.createVerticalStrut(BUTTON_GAP));
        add(enterUser);
        add(message);

        enterUser.addActionListener(e -> {
            controller.accept(this.getUsername());
        });
    }

    public void setController(final LoadUserController controller) {
        this.controller = controller;
    }

    private String getUsername() {
        return userInput.getText();
    }

    @Override
    public void userLoaded() {
        String outputMessage = viewModel.getState().getMessage();
        if (viewModel.getState().isFailFlag()) {
            message.setForeground(viewModel.getState().getErrorColor());
        } else if (viewModel.getState().isSameUser()) {
            message.setForeground(viewModel.getState().getWarningColor());
        } else {
            message.setForeground(viewModel.getState().getSuccessColor());
            // Shows the username when a user is loaded automatically at startup
            userInput.setText(viewModel.getState().getUsername());
        }
        this.message.setText(outputMessage.isEmpty() ? " " : outputMessage);
    }
}
