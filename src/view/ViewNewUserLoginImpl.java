package view;

import javax.swing.JPanel;

import controller.ControllerLogin;
import login.LoginTypes;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagLayout;
import java.awt.Image;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JComponent;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.Box;
import javax.swing.ImageIcon;

public class ViewNewUserLoginImpl extends JPanel implements View {

    private static final long serialVersionUID = 1L;

    private final ControllerLogin controller;

    private Dimension frameDim;
    private JTextField nameField;
    private JPasswordField passwordField;
    private JTextField countryField;
    private JTextField ageField;

    public ViewNewUserLoginImpl(ControllerLogin controllerLogin) {
        this.controller = controllerLogin;
    }

    @Override
    public void initView(Dimension frameDimension) {
        this.frameDim = frameDimension;

        setLayout(new BorderLayout(0, 0));

        final JPanel pCenter = new JPanel();
        pCenter.setBackground(Color.BLACK);
        add(pCenter, BorderLayout.CENTER);
        final GridBagLayout gbl_panel = new GridBagLayout();
        gbl_panel.columnWidths = new int[] { 0, 0, 0, 0 };
        gbl_panel.rowHeights = new int[] { 0, 0, 0, 0, 0, 0, 0, 0, 0 };
        gbl_panel.columnWeights = new double[] { 1.0, 1.0, 1.0, Double.MIN_VALUE };
        gbl_panel.rowWeights = new double[] { 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 0.0, 1.0 };// Double.MIN_VALUE};
        pCenter.setLayout(gbl_panel);

        final Component verticalGlue = Box.createVerticalGlue();
        final GridBagConstraints gbc_verticalGlue = new GridBagConstraints();
        gbc_verticalGlue.insets = new Insets(0, 0, 5, 5);
        gbc_verticalGlue.gridx = 1;
        gbc_verticalGlue.gridy = 0;
        pCenter.add(verticalGlue, gbc_verticalGlue);

        final JLabel newPlayerLabel = new JLabel("NEW PLAYER", SwingConstants.CENTER);
        newPlayerLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, this.frameDim.height / 30));
        newPlayerLabel.setForeground(Color.GREEN);
        final GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
        gbc_lblNewLabel.insets = new Insets(0, 0, 5, 5);
        gbc_lblNewLabel.gridx = 1;
        gbc_lblNewLabel.gridy = 1;
        pCenter.add(newPlayerLabel, gbc_lblNewLabel);

        final JLabel userLabel = new JLabel("User name: ");
        this.colorsAndFontMinorLabel(userLabel);
        GridBagConstraints gbc_lblNewLabel_1 = new GridBagConstraints();
        gbc_lblNewLabel_1.anchor = GridBagConstraints.EAST;
        gbc_lblNewLabel_1.insets = new Insets(0, 0, 5, 5);
        gbc_lblNewLabel_1.gridx = 0;
        gbc_lblNewLabel_1.gridy = 2;
        pCenter.add(userLabel, gbc_lblNewLabel_1);

        this.nameField = new JTextField();
        final GridBagConstraints gbc_textField = new GridBagConstraints();
        gbc_textField.fill = GridBagConstraints.HORIZONTAL;
        gbc_textField.insets = new Insets(0, 0, 5, 5);
        gbc_textField.gridx = 1;
        gbc_textField.gridy = 2;
        pCenter.add(nameField, gbc_textField);
        nameField.setColumns(10);

        final JLabel lblNewLabel_5 = new JLabel("New label");
        this.setIconLabel(lblNewLabel_5);
        final GridBagConstraints gbc_lblNewLabel_5 = new GridBagConstraints();
        gbc_lblNewLabel_5.anchor = GridBagConstraints.WEST;
        gbc_lblNewLabel_5.insets = new Insets(0, 0, 5, 0);
        gbc_lblNewLabel_5.gridx = 2;
        gbc_lblNewLabel_5.gridy = 2;
        pCenter.add(lblNewLabel_5, gbc_lblNewLabel_5);

        final JLabel passwordLabel = new JLabel("Password: ");
        this.colorsAndFontMinorLabel(passwordLabel);
        final GridBagConstraints gbc_lblNewLabel_2 = new GridBagConstraints();
        gbc_lblNewLabel_2.anchor = GridBagConstraints.EAST;
        gbc_lblNewLabel_2.insets = new Insets(0, 0, 5, 5);
        gbc_lblNewLabel_2.gridx = 0;
        gbc_lblNewLabel_2.gridy = 3;
        pCenter.add(passwordLabel, gbc_lblNewLabel_2);

        this.passwordField = new JPasswordField();
        final GridBagConstraints gbc_passwordField = new GridBagConstraints();
        gbc_passwordField.fill = GridBagConstraints.HORIZONTAL;
        gbc_passwordField.insets = new Insets(0, 0, 5, 5);
        gbc_passwordField.gridx = 1;
        gbc_passwordField.gridy = 3;
        pCenter.add(passwordField, gbc_passwordField);

        final JLabel lblNewLabel_6 = new JLabel("New label");
        this.setIconLabel(lblNewLabel_6);
        final GridBagConstraints gbc_lblNewLabel_6 = new GridBagConstraints();
        gbc_lblNewLabel_6.anchor = GridBagConstraints.WEST;
        gbc_lblNewLabel_6.insets = new Insets(0, 0, 5, 0);
        gbc_lblNewLabel_6.gridx = 2;
        gbc_lblNewLabel_6.gridy = 3;
        pCenter.add(lblNewLabel_6, gbc_lblNewLabel_6);

        final JLabel countryLabel = new JLabel("Country");
        this.colorsAndFontMinorLabel(countryLabel);
        final GridBagConstraints gbc_lblNewLabel_3 = new GridBagConstraints();
        gbc_lblNewLabel_3.anchor = GridBagConstraints.EAST;
        gbc_lblNewLabel_3.insets = new Insets(0, 0, 5, 5);
        gbc_lblNewLabel_3.gridx = 0;
        gbc_lblNewLabel_3.gridy = 4;
        pCenter.add(countryLabel, gbc_lblNewLabel_3);

        this.countryField = new JTextField();
        final GridBagConstraints gbc_textField_1 = new GridBagConstraints();
        gbc_textField_1.fill = GridBagConstraints.HORIZONTAL;
        gbc_textField_1.insets = new Insets(0, 0, 5, 5);
        gbc_textField_1.gridx = 1;
        gbc_textField_1.gridy = 4;
        pCenter.add(countryField, gbc_textField_1);
        countryField.setColumns(10);

        final JLabel lblNewLabel_7 = new JLabel("New label");
        this.setIconLabel(lblNewLabel_7);
        final GridBagConstraints gbc_lblNewLabel_7 = new GridBagConstraints();
        gbc_lblNewLabel_7.anchor = GridBagConstraints.WEST;
        gbc_lblNewLabel_7.insets = new Insets(0, 0, 5, 0);
        gbc_lblNewLabel_7.gridx = 2;
        gbc_lblNewLabel_7.gridy = 4;
        pCenter.add(lblNewLabel_7, gbc_lblNewLabel_7);

        final JLabel ageLabel = new JLabel("Age");
        this.colorsAndFontMinorLabel(ageLabel);
        final GridBagConstraints gbc_lblAge = new GridBagConstraints();
        gbc_lblAge.anchor = GridBagConstraints.EAST;
        gbc_lblAge.insets = new Insets(0, 0, 5, 5);
        gbc_lblAge.gridx = 0;
        gbc_lblAge.gridy = 5;
        pCenter.add(ageLabel, gbc_lblAge);

        this.ageField = new JTextField();
        final GridBagConstraints gbc_textField_2 = new GridBagConstraints();
        gbc_textField_2.fill = GridBagConstraints.HORIZONTAL;
        gbc_textField_2.insets = new Insets(0, 0, 5, 5);
        gbc_textField_2.gridx = 1;
        gbc_textField_2.gridy = 5;
        pCenter.add(ageField, gbc_textField_2);
        ageField.setColumns(10);

        final JLabel lblNewLabel_8 = new JLabel("New label");
        this.setIconLabel(lblNewLabel_8);
        final GridBagConstraints gbc_lblNewLabel_8 = new GridBagConstraints();
        gbc_lblNewLabel_8.anchor = GridBagConstraints.WEST;
        gbc_lblNewLabel_8.insets = new Insets(0, 0, 5, 0);
        gbc_lblNewLabel_8.gridx = 2;
        gbc_lblNewLabel_8.gridy = 5;
        pCenter.add(lblNewLabel_8, gbc_lblNewLabel_8);

        final JButton btnCreate = new JButton("create");
        this.colorsAndFontButton(btnCreate);
        btnCreate.addActionListener(e -> this.checkCreate());
        final GridBagConstraints gbc_btnCreate = new GridBagConstraints();
        gbc_btnCreate.fill = GridBagConstraints.HORIZONTAL;
        gbc_btnCreate.insets = new Insets(0, 0, 5, 5);
        gbc_btnCreate.gridx = 1;
        gbc_btnCreate.gridy = 6;
        pCenter.add(btnCreate, gbc_btnCreate);

        final JButton bntBack = new JButton("BACK");
        this.colorsAndFontButton(bntBack);
        bntBack.addActionListener(e -> this.controller.switchView(LoginTypes.GENERAL));
        final GridBagConstraints gbc_btnNewButton = new GridBagConstraints();
        gbc_btnNewButton.anchor = GridBagConstraints.EAST;
        gbc_btnNewButton.insets = new Insets(0, 0, 5, 5);
        gbc_btnNewButton.gridx = 0;
        gbc_btnNewButton.gridy = 7;
        pCenter.add(bntBack, gbc_btnNewButton);

        final JButton btnMenu = new JButton("MENU");
        this.colorsAndFontButton(btnMenu);
        btnMenu.addActionListener(e -> this.controller.backToMenu());
        final GridBagConstraints gbc_btnNewButton_1 = new GridBagConstraints();
        gbc_btnNewButton_1.anchor = GridBagConstraints.WEST;
        gbc_btnNewButton_1.insets = new Insets(0, 0, 5, 0);
        gbc_btnNewButton_1.gridx = 2;
        gbc_btnNewButton_1.gridy = 7;
        pCenter.add(btnMenu, gbc_btnNewButton_1);

        Component verticalGlue_1 = Box.createVerticalGlue();
        GridBagConstraints gbc_verticalGlue_1 = new GridBagConstraints();
        gbc_verticalGlue_1.insets = new Insets(0, 0, 0, 5);
        gbc_verticalGlue_1.gridx = 1;
        gbc_verticalGlue_1.gridy = 8;
        pCenter.add(verticalGlue_1, gbc_verticalGlue_1);

        Component verticalStrut = Box.createVerticalStrut(this.frameDim.height / 5);
        add(verticalStrut, BorderLayout.SOUTH);

        Component horizontalStrut_1 = Box.createHorizontalStrut(this.frameDim.width / 5);
        add(horizontalStrut_1, BorderLayout.WEST);

        Component horizontalStrut_2 = Box.createHorizontalStrut(this.frameDim.width / 5);
        add(horizontalStrut_2, BorderLayout.EAST);

        Component verticalStrut_1 = Box.createVerticalStrut(this.frameDim.height / 5);
        add(verticalStrut_1, BorderLayout.NORTH);
    }

    private boolean checkAllFieldFill() {
        Boolean answer = true;
        if (this.nameField.getText().isBlank() || this.passwordField.getPassword().length == 0
                || this.countryField.getText().isBlank() || this.ageField.getText().isBlank()) {
            answer = false;
        }
        return answer;
    }

    private void checkCreate() {
        if (this.checkAllFieldFill()) {
            try {
                final byte[] temp = new String(this.passwordField.getPassword()).getBytes(StandardCharsets.UTF_8);
                this.controller.createPlayer(this.nameField.getText(), Base64.getEncoder().encodeToString(temp),
                        this.countryField.getText(), Integer.parseInt(this.ageField.getText()));
                this.controller.backToMenu();
            } catch (NumberFormatException ageNotNumber) {
                JOptionPane.showMessageDialog(this, "Age has to be a number.", "Age", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException wrongAge) {
                JOptionPane.showMessageDialog(this, "Age has to be > 0.", "Age", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalStateException playerPresent) {
                JOptionPane.showMessageDialog(this, "This username already exists.", "Change username",
                        JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "All fileds have to be fill to create a new player.", "Empty field/s",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public JPanel getMainPanel() {
        return this;
    }

    @Override
    public void paintComponent(final Graphics g) {

        final Image background = (new ImageIcon(ClassLoader.getSystemResource("backgroundLogin.jpg"))).getImage();
        g.drawImage(background, 0, 0, this.getWidth(), this.getHeight(), this);

    }

    private void colorsAndFontButton(final JComponent component) {
        final Font tempFont = new Font(Font.MONOSPACED, Font.PLAIN, this.frameDim.height / 30);
        component.setBackground(Color.GREEN);
        component.setForeground(Color.BLACK);
        component.setFont(tempFont);
    }

    private void colorsAndFontMinorLabel(final JLabel component) {
        final Font tempFont = new Font(Font.MONOSPACED, Font.PLAIN, this.frameDim.height / 40);
        component.setBackground(Color.BLACK);
        component.setForeground(Color.GREEN);
        component.setFont(tempFont);
    }

    // TODO Set icon image and mouseListener
    private void setIconLabel(final JLabel component) {
        component.setForeground(Color.BLACK);
    }
}
