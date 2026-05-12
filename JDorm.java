/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author mudau
 */
    import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;

public class JDorm extends JFrame {

    private JTextArea textArea;

    private String[] options = {
            "Private Room",
            "Internet Connection",
            "Cable TV Connection",
            "Microwave",
            "Refrigerator"
    };

    private JCheckBox[] checkBoxes;

    public JDorm() {

        setTitle("Dormitory Room Options");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel checkPanel = new JPanel(new GridLayout(0, 1));

        checkPanel.setBorder(
                BorderFactory.createTitledBorder("Select Room Options")
        );

        checkBoxes = new JCheckBox[options.length];

        for (int i = 0; i < options.length; i++) {

            checkBoxes[i] = new JCheckBox(options[i]);

            checkBoxes[i].addItemListener(this::handleSelection);

            checkPanel.add(checkBoxes[i]);
        }

        textArea = new JTextArea(10, 30);

        textArea.setEditable(false);

        textArea.setText(
                "Options not yet selected:\n" +
                "Private Room\n" +
                "Internet Connection\n" +
                "Cable TV Connection\n" +
                "Microwave\n" +
                "Refrigerator\n\n"
        );

        JScrollPane scrollPane = new JScrollPane(textArea);

        add(checkPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private void handleSelection(ItemEvent e) {

        JCheckBox source = (JCheckBox) e.getItem();

        if (e.getStateChange() == ItemEvent.SELECTED) {

            textArea.append(source.getText() + " selected\n");

        } else {

            textArea.append(source.getText() + " deselected\n");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new JDorm());
    }
}
    

