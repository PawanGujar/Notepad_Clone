
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class NotePad_Copy extends JFrame implements ActionListener,MouseMotionListener,MouseListener {
    Container pane = getContentPane();
    JMenuBar menuBar = new JMenuBar();
    JMenu File = new JMenu("File");
    JMenuItem New = new JMenuItem("New", 'N');
    JMenuItem Newwindow = new JMenuItem("New Window", 'W');
    JMenuItem Open = new JMenuItem("Open",'O');
    JMenuItem Save = new JMenuItem("Save");
//    JPanel savepanel = new JPanel();
    JMenuItem Clear = new JMenuItem("Clear All Text",'C');
    JMenuItem Exit = new JMenuItem("Exit",'E');
    JMenu Format = new JMenu("Format");
    JCheckBoxMenuItem Wordwrap = new JCheckBoxMenuItem("Word Wrap");
    JMenu Font = new JMenu("Font");
    JCheckBox Bold = new JCheckBox("Bold");
    JCheckBox Italic = new JCheckBox("Italic");
    JCheckBox Serif = new JCheckBox("Serif");
    JCheckBox Monospaced = new JCheckBox("Monospaced");
    JCheckBox Dialog = new JCheckBox("Dialog");
    ButtonGroup buttonGroup;
//    JComboBox<String> Face = new JComboBox<>();
//    JPanel FacePanel = new JPanel();
//    JSpinner facespiner = new JSpinner();
    JMenu ChooseColor = new JMenu("Choose Color");
    JMenu Backgroundcolor = new JMenu("Background Color");
    JMenu Foregroundcolor = new JMenu("Foreground Color");

    JMenu Extra = new JMenu("Extra For Fun");
    JMenuItem Tempconverter = new JMenuItem("Temperature Converter",'T');
    JMenuItem Agecalculator = new JMenuItem("Age Calculator",'A');
    JMenuItem Alphnum = new JMenuItem("Alphabet/Number vice versa",'A');
    //JMenuItem Secconversion = new JMenuItem("Seconds Conversion",'S');
    JMenuItem Marksshits = new JMenuItem("Mark Sheet",'M');
    JMenuItem Upercasetolowercase = new JMenuItem("Uppercase to Lowercase vice versa",'U');
    JMenuItem Strcompare = new JMenuItem("String Comparison",'S');

    JMenu Help = new JMenu("Help");
    JMenuItem About = new JMenuItem("Read About It",'A');

    JTextArea Editor = new JTextArea();
    JScrollPane Scrolpane = new JScrollPane(Editor);

    JPanel colorpanel = new JPanel();
    JPanel colorpanel2 = new JPanel();
    JColorChooser colorChooser = new JColorChooser();
    JButton ok = new JButton("OK");
    JColorChooser colorChooser2 = new JColorChooser();
    JButton ok2 = new JButton("OK");

    JSlider slider = new JSlider(SwingConstants.HORIZONTAL,0,100,30);
    NotePad_Copy(){
        setTitle("Hello in NOTEPAD");
        setBounds(400,100,700,400);

        pane.setLayout(new BorderLayout());
        pane.add(menuBar,BorderLayout.NORTH);

        menuBar.add(File);
        File.setMnemonic('F');
        File.add(New);
        New.addActionListener(this);
        File.add(Newwindow);
        Newwindow.addActionListener(this);
        File.addSeparator();
        File.add(Open);
        Open.addActionListener(this);
        File.add(Save);
        Save.setMnemonic('S');
        Save.addActionListener(this);
        File.addSeparator();
        File.add(Clear);
        Clear.addActionListener(this);
        File.add(Exit);
        Exit.addActionListener(this);

        menuBar.add(Format);
        Format.setMnemonic('F');
        Format.add(Wordwrap);
        Wordwrap.addActionListener(this);
        Format.addSeparator();
        slider.setMajorTickSpacing(50);
        slider.setMinorTickSpacing(5);
        slider.setValue(20);
        slider.setPaintLabels(true);
        slider.setPaintTicks(true);
        slider.setPaintTrack(true);
        slider.setSnapToTicks(true);
        slider.addMouseMotionListener(this);
        Format.add(Font);
        Font.setMnemonic('F');
//        Font.add(Face);
//        String[] styles = {"Serif","SansSerif","Monospaced"};
//        Face = new JComboBox(styles);
//        Face.setEditable(true);
//        Face.addMouseListener(this);
        Font.add(Bold);
        Font.add(Italic);
        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(Serif);
        buttonGroup.add(Monospaced);
        buttonGroup.add(Dialog);
        Font.add(Serif);
        Font.add(Monospaced);
        Font.add(Dialog);
//        Face.addItem("Serif");
//        Face.addItem("SansSerif");
//        Face.addItem("Monospaced");
//        Face.addItem("Dialog");
//        Face.addItem("DialogInput");
        Bold.addActionListener(this);
        Italic.addActionListener(this);
        Serif.addActionListener(this);
        Monospaced.addActionListener(this);
        Dialog.addActionListener(this);

//        Font.add(facespiner);

        Format.add(ChooseColor);
        ChooseColor.setMnemonic('C');
        ChooseColor.add(Backgroundcolor);
        Backgroundcolor.add(colorpanel);
        colorpanel.add(colorChooser);
        colorpanel.add(ok);
        ChooseColor.add(Foregroundcolor);
        Foregroundcolor.add(colorpanel2);
        colorpanel2.add(colorChooser2);
        colorpanel2.add(ok2);
        colorChooser.addMouseListener(this);
        colorChooser2.addMouseListener(this);
        ok2.addMouseListener(this);
        ok2.addMouseListener(this);
        colorpanel.addMouseListener(this);
        colorpanel2.addMouseListener(this);

        menuBar.add(Extra);
        Extra.setMnemonic('E');
        Extra.add(Tempconverter);
        Tempconverter.addActionListener(this);
        Extra.add(Agecalculator);
        Agecalculator.addActionListener(this);
        Extra.add(Alphnum);
        Alphnum.addActionListener(this);
        //Extra.add(Secconversion);
        //Secconversion.addActionListener(this);
        Extra.add(Marksshits);
        Marksshits.addActionListener(this);
        Extra.add(Upercasetolowercase);
        Upercasetolowercase.addActionListener(this);
        Extra.add(Strcompare);
        Strcompare.addActionListener(this);

        menuBar.add(Help);
        Help.setMnemonic('H');
        Help.add(About);
        About.addActionListener(this);

        Editor.setToolTipText("Write here");
        Editor.setMargin(new Insets(10,10,10,10));
        Editor.setFont(new Font("", java.awt.Font.PLAIN,22));
        Editor.addMouseMotionListener(this);
        Scrolpane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        Scrolpane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        pane.add(Scrolpane);

        pane.add(slider,BorderLayout.SOUTH);
        colorpanel.setLayout(new FlowLayout());
        colorpanel2.setLayout(new FlowLayout());

//        New.setAccelerator(KeyStroke.getKeyStroke("Ctrl+N"));
//        Open.setAccelerator(KeyStroke.getKeyStroke("Ctrl+O"));
//        Save.setAccelerator(KeyStroke.getKeyStroke("Ctrl+S"));
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Tempconverter){
            new Temperature_Converter();
        }
        if (e.getSource() == Agecalculator){
            new Age_Calculator();
        }
//        if (e.getSource() == Alphnum){
//            new Alphabet_number_viceversa();
//        }
//        if (e.getSource() == Secconversion){
//            new Seconds_conversion();
//        }
//        if (e.getSource() == Marksshits){
//            new Marksheet();
//        }
//        if (e.getSource() == Upercasetolowercase){
//            new To_upercase();
//        }
//        if (e.getSource() == Strcompare){
//            new String_Comparison();
//        }
        if (e.getSource() == Open){
            JFileChooser openfile = new JFileChooser();
            int response = openfile.showOpenDialog(null);
            if (response == JFileChooser.APPROVE_OPTION) {
                File file = new File(openfile.getSelectedFile().getAbsolutePath());
//                System.out.println(file);
                try {
                    BufferedReader reader = new BufferedReader(new FileReader(file));
                    String line;
                    while ((line = reader.readLine()) != null) {
//                        JOptionPane.showMessageDialog(null,line,"Hello in OpenFile",JOptionPane.INFORMATION_MESSAGE);
                        System.out.println(line);
                    }
                    reader.close();
                } catch (IOException r) {
                    r.printStackTrace();
                }
            }
        }
        if (e.getSource() == Save){
            JFileChooser savefile = new JFileChooser();
            int response = savefile.showSaveDialog(null);
            if (response == JFileChooser.APPROVE_OPTION) {
                File file = new File(savefile.getSelectedFile().getAbsolutePath());
//                System.out.println(file);
                try {
                    FileWriter fileWriter = new FileWriter(file);
                    fileWriter.write(Editor.getText());
                    fileWriter.flush();
                    fileWriter.close();
                }catch (IOException q){
                    System.out.println(q);
                }
            }
        }
        if (e.getSource() == New){
            new NotePad_Copy();
            dispose();
        }
        if(e.getSource() == Newwindow){
            new NotePad_Copy();
            setBounds(0,0,700,400);
            setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        }

//        boolean check = true;
        if (Wordwrap.isSelected()){
            Editor.setLineWrap(true);
        }else{
            Editor.setLineWrap(false);
        }
        if (e.getSource() == About){
            new Text_Area_class();
            dispose();
        }
        if (e.getSource() == Clear){
            Editor.setText("");
        }
        if (e.getSource() == Exit){
            System.exit(0);
        }
        if (Bold.isSelected()){
            Editor.setFont(new Font("", java.awt.Font.BOLD,slider.getValue()));
        }
        else if (Italic.isSelected()){
            Editor.setFont(new Font("", java.awt.Font.ITALIC,22));
        }else{
            Editor.setFont(new Font("", java.awt.Font.PLAIN,slider.getValue()));
        }
        if (Italic.isSelected() && Bold.isSelected()){
            Editor.setFont(new Font("", java.awt.Font.BOLD+ java.awt.Font.ITALIC, slider.getValue()));
        }


//            if (Italic.isSelected() && Bold.isSelected() && Serif.isSelected()){
//                Editor.setFont(new Font("Serif", java.awt.Font.BOLD+ java.awt.Font.ITALIC, slider.getValue()));
//            }else if (Italic.isSelected() && Bold.isSelected() && Monospaced.isSelected()){
//                Editor.setFont(new Font("Monospaced", java.awt.Font.BOLD+ java.awt.Font.ITALIC, slider.getValue()));
//            }else if (Italic.isSelected() && Bold.isSelected() && Dialog.isSelected()){
//                Editor.setFont(new Font("Dialog", java.awt.Font.BOLD+ java.awt.Font.ITALIC, slider.getValue()));
//            }
        else if (Serif.isSelected()){
            Editor.setFont(new Font("Serif", java.awt.Font.PLAIN,slider.getValue()));
        }
        else if (Monospaced.isSelected()){
            Editor.setFont(new Font("Monospaced", java.awt.Font.PLAIN,slider.getValue()));
        }
        else if (Dialog.isSelected()){
            Editor.setFont(new Font("Dialog", java.awt.Font.PLAIN,slider.getValue()));
        }


    }
    public static void main(String[] args) {
        new NotePad_Copy();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (e.getSource() == slider){
            Editor.setFont(new Font("", java.awt.Font.PLAIN,slider.getValue()));
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {

    }

    @Override
    public void mouseClicked(MouseEvent e) {
//        if (e.getSource() == Face){
//            Editor.setFont(new Font(Face.getItemAt(Face.getSelectedIndex()), java.awt.Font.PLAIN,22));
//        }
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        if (e.getSource() == colorChooser) {
            Editor.setBackground(colorChooser.getColor());
        }
        if (e.getSource() == colorChooser2) {
            Editor.setForeground(colorChooser2.getColor());
        }if (e.getSource() == colorpanel) {
            Editor.setBackground(colorChooser.getColor());
        }
        if (e.getSource() == colorpanel2) {
            Editor.setForeground(colorChooser2.getColor());
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        if (e.getSource() == ok) {
            Editor.setBackground(colorChooser.getColor());
        }
        if (e.getSource() == ok2) {
            Editor.setForeground(colorChooser2.getColor());
        }
    }
}
