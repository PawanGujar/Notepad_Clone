import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Temperature_Converter extends JFrame {
    private JLabel Lcentigrade,Lfaherenheit;
    private JTextField TFcenti,TFfahe;
    private Fahrenheithandler fh;
    private Centigradehandler ch;
    public Temperature_Converter(){
        setTitle("Hello in Temperature Converter");
//        setSize(300,200);
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        setBounds(500,150,300,150);

        Container pane = getContentPane();
        setLayout(new GridLayout(2,2));
        pane.setBackground(new Color(0x8200FF));

        Lcentigrade = new JLabel("Centigrade:");
        Lcentigrade.setBackground(new Color(0xCB6CB0));
        Lcentigrade.setForeground(Color.white);
        pane.add(Lcentigrade);

        TFcenti = new JTextField(8);
        TFcenti.setBackground(new Color(0x77613F));
        TFcenti.setForeground(Color.WHITE);
        ch = new Centigradehandler();
        TFcenti.addActionListener(ch);
        pane.add(TFcenti);

        Lfaherenheit = new JLabel("Fahrenheit:");
        Lfaherenheit.setBackground(Color.red);
        Lfaherenheit.setForeground(Color.white);
        pane.add(Lfaherenheit);

        TFfahe = new JTextField(8);
        TFfahe.setBackground(new Color(0x364D59));
        TFfahe.setForeground(Color.WHITE);
        fh=new Fahrenheithandler();
        TFfahe.addActionListener(fh);
        pane.add(TFfahe);
    }
    public static void main(String[] args) {
        Temperature_Converter tc = new Temperature_Converter();
    }
    private class Fahrenheithandler implements ActionListener{
        public void actionPerformed(ActionEvent e) {
            double a,fahrenheit;
            a = Double.parseDouble(TFcenti.getText());
            fahrenheit = (9.0/5.0) * a+32;
            TFfahe.setText(String.format("%.2f", fahrenheit));
        }
    }
    private class Centigradehandler implements ActionListener{
        public void actionPerformed(ActionEvent e) {
            double b,centigrade;
            b = Double.parseDouble(TFfahe.getText());
            centigrade = 5.0/9.0 * (b - 32);
            TFcenti.setText(String.format("%.2f", centigrade));
        }
    }


}
