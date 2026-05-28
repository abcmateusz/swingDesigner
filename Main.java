import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Kalkulator BMI");

        kalkulatorBmi bmi = new kalkulatorBmi();

        frame.setContentPane(bmi.panelMain);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.pack();

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }
}