import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class kalkulatorBmi {
    public JPanel panelMain;
    private JButton ok;
    private JTextField waga;
    private JTextField wzrost;
    private JLabel wynik;

    public kalkulatorBmi() {

        ok.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {

                    double w = Double.parseDouble(waga.getText());
                    double wz = Double.parseDouble(wzrost.getText());

                    wz = wz / 100;

                    double bmi = w / (wz * wz);

                    wynik.setText("BMI = " + String.format("%.2f", bmi));

                } catch (NumberFormatException ex) {

                    wynik.setText("blad");

                }
            }
        });
    }

    public static class panelMain {
    }

    public static class Main {
    }
}