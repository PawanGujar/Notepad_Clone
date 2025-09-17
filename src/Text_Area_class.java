import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Text_Area_class extends JFrame implements ActionListener {
    private JTextArea About= new JTextArea();
    private JButton back = new JButton("<- Back");
    private JFrame frame = new JFrame();

    Container pane = getContentPane();
    public Text_Area_class(){

        setBounds(500,100,500,500);
        setVisible(true);
        setResizable(false);
//        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());
//        pane.setLayout(new GridLayout(2,2));
        About.setText("\n\tMy name is Pawan Kumar Gujar ..."+"\nHello this is Manu class demonstration, \nin which " +
                        "different Manus are added \nin manubar and in" +
                " " +
                "manus,\nother manus are also added and you can access \nall these activities to  change the font " +
                "\nstyles, size , Background and Foreground \ncolors of text Area,,so try it thank you....");
//        About.setText("My name si Pawan Kumar Gujar ...Hello this is Manu class demonstration, in which different Manus are added \nin manubar and in" +
//                " " +
//                "manus,other manus are also added and you can access all these activities to  change the font " +
//                "styles, size , Background and Foreground colors of text Area,,so try it thank you....");
        About.setFont(new Font("SansSerif",Font.ITALIC,18));
        pane.add(About,BorderLayout.CENTER);
        About.setBackground(new Color(0x53A3B6));
        About.setForeground(new Color(0));
        About.setEditable(false);
        About.setLineWrap(true);
        About.setMargin(new Insets(10,10,10,10));
//        back.setAlignmentX(0);
        pane.add(back,BorderLayout.NORTH);
        back.setAlignmentX(0);
        back.setAlignmentY(0);
        back.addActionListener(this);
        back.setEnabled(true);
        frame.dispose();
    }

    public static void main(String[] args) {
        Text_Area_class text_area_class = new Text_Area_class();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==back) {
            new NotePad_Copy();
            back.setEnabled(false);
            dispose();

        }
    }
}
