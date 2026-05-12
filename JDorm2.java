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

public class JDorm2 extends JFrame {

    private JTextArea textArea;

    private String[] options = {
            "Private Room",
            "Internet Connection",
            "Cable TV Connection",
            "Microwave",
            "Refrigerator"
    };

    private JCheckBox[] checkBoxes;

    public JDorm2() {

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

            checkBoxes[i].addItemListener(this::updateChoices);

            checkPanel.add(checkBoxes[i]);
        }

        textArea = new JTextArea(10, 30);

        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);

        add(checkPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);

        updateTextArea();

        setVisible(true);
    }

    private void updateChoices(ItemEvent e) {

        updateTextArea();
    }

    private void updateTextArea() {

        textArea.setText("Current Choices:\n\n");

        boolean selected = false;

        for (JCheckBox checkBox : checkBoxes) {

            if (checkBox.isSelected()) {

                textArea.append(checkBox.getText() + "\n");

                selected = true;
            }
        }

        if (!selected) {

            textArea.append("No options selected.");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new JDorm2());
    }
}
    

