

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.Period;
import java.util.Date;

public class Age_Calculator extends JFrame implements ActionListener {
        private JLabel Lbirthdate = new JLabel("Enter Date of birth:");
        private JSpinner TFbirthdate1 = new JSpinner();
        private JSpinner TFbirthdate2 = new JSpinner();
        private JSpinner TFbirthdate3 = new JSpinner();
        private JLabel Ltoday = new JLabel("Enter Current Date:");
        private JTextField TFtoday1 = new JTextField(4);
        private JTextField TFtoday2 = new JTextField(2);
        private JTextField TFtoday3 = new JTextField(2);
        private JLabel display = new JLabel("");
        private JButton JBsubmit = new JButton("Submit");
        private JButton JBclear = new JButton("Clear All");
    public Age_Calculator(){
        setTitle("Age Calculator");
//        setSize(300,300);

        setResizable(false);
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setBounds(600,100,300,200);

        Container pane = getContentPane();
        pane.setLayout(new BorderLayout());
        pane.setBackground(new Color(5, 124, 5));

        JPanel panel1 = new JPanel();
        JPanel panel2 = new JPanel();
        JPanel panel3 = new JPanel();
        Lbirthdate.setForeground(Color.white);
        Ltoday.setForeground(Color.white);
        JBsubmit.setForeground(Color.white);
        JBclear.setForeground(Color.white);
        display.setForeground(Color.GREEN);
        panel1.setBackground(new Color(101, 24, 234));
        panel2.setBackground(new Color(236, 163, 36));
        panel3.setBackground(new Color(232, 82, 151));
        JBsubmit.setBackground(new Color(121, 26, 131));
        JBclear.setBackground(new Color(223, 162, 232));
        display.setBackground(new Color(0xA145FA));
        pane.add(panel3,BorderLayout.NORTH);
        panel3.setLayout(new GridLayout(4,3,4,4));
        panel3.add(panel1);
        panel3.add(panel2);
        panel3.add(JBsubmit);
        panel3.add(JBclear);
        TFbirthdate1.setToolTipText("Enter Year");
        TFbirthdate2.setToolTipText("Enter Month");
        TFbirthdate3.setToolTipText("Enter Day");
        TFtoday1.setToolTipText("Enter Year");
        TFtoday2.setToolTipText("Enter Month");
        TFtoday3.setToolTipText("Enter Day");

//        TFbirthdate1.setMinimumSize(new Dimension(40,30));
        TFbirthdate1.setModel(new SpinnerNumberModel(2001,1990,2030, 1));
        TFbirthdate2.setModel(new SpinnerNumberModel(1,1,12, 1));
        TFbirthdate3.setModel(new SpinnerNumberModel(1,1,31, 1));

        TFtoday1.setText(String.format("%tY",new Date()));
        TFtoday2.setText(String.format("%tm",new Date()));
        TFtoday3.setText(String.format("%td",new Date()));

        panel1.add(Lbirthdate);
        panel1.add(TFbirthdate1);
        panel1.add(TFbirthdate2);
        panel1.add(TFbirthdate3);
        panel2.add(Ltoday);
        panel2.add(TFtoday1);
        panel2.add(TFtoday2);
        panel2.add(TFtoday3);
        JBsubmit.addActionListener(this);
        JBclear.addActionListener(this);
        pane.add(display,BorderLayout.CENTER);
        setVisible(true);
    }
    public static void main(String[] args) {
        Age_Calculator age_calculator = new Age_Calculator();
    }
    @Override
    public void actionPerformed(ActionEvent e) {

        int tf1,tf2,tf3,tt1,tt2,tt3;
        tf1 = (int) TFbirthdate1.getValue();
        tf2 = (int) TFbirthdate2.getValue();
        tf3 = (int) TFbirthdate3.getValue();

//        LocalDate tyear = LocalDate.now();
//        LocalDate tmonth = LocalDate.now();
//        LocalDate tday = LocalDate.now();
//        TFtoday1.setText(""+tyear.getYear());
//        TFtoday2.setText(""+tmonth.getMonth());
//        TFtoday3.setText(""+tday.getDayOfMonth());

        tt1 = Integer.parseInt(TFtoday1.getText());
        tt2 = Integer.parseInt(TFtoday2.getText());
        tt3 = Integer.parseInt(TFtoday3.getText());

        LocalDate bdate = LocalDate.of(tf1,tf2,tf3);
        LocalDate tdate = LocalDate.of(tt1,tt2,tt3);
        Period period = Period.between(bdate,tdate);
        display.setText("Your Age is:" + period.getYears() + " Years " + period.getMonths() + " Months and " + period.getDays() + " " +
                "Days.");
//        display.setBackground(new Color(164, 43, 43));
//        double days = period.getDays();
//        double months = period.getMonths()*30.0;
//        double years = period.getYears()*365.0;
//        if (((tf2 == tt2) && (tf3 == tt3))) {
//            display.setText("Happy Birthday,your age is: "+period.getYears());
//        }
//        else
//            display.setText("Your Age is:" + period.getYears() + " Years " + period.getMonths() + " Months and " + period.getDays() + " " +
//                    "Days.");
//        display.setText(" "+period.getYears());
//        display.setText(" "+period.getMonths());
//        display.setText(" "+period.getDays());
//        display.setText(""+days+" "+months+" "+years);
        Object source = e.getSource();
        if (source==JBclear){
//            TFbirthdate1.setValue("");
//            TFbirthdate2.setValue("");
//            TFbirthdate3.setValue("");
            TFtoday1.setText("");
            TFtoday2.setText("");
            TFtoday3.setText("");
            display.setText("");
        }
    }
}
