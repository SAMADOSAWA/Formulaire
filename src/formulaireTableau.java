import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;


public class formulaireTableau extends JFrame {
    private JLabel lId,lUsername,lFullname,lDate,lContry,lRole,lActivite;
    private JTextField tID, tUsername ,tContry,tDate;
    private JComboBox cRole;
    private JTextArea tFullname;
    private JCheckBox cActif;
    private DefaultTableModel model;
    private JPanel container=new JPanel();
    private JPanel table;


    public formulaireTableau(){
        this.setTitle("mon formulaire");
        this.setSize(700,235);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setContentPane(container);


        initComportement();
        this.setVisible(true);
    }
    public void initComportement(){
        JPanel panButton=new JPanel();
        panButton.setPreferredSize(new Dimension(700,60));
        JButton bSave = new JButton("save");
        JButton bCancel=new JButton("cancel");

        bSave.setPreferredSize(new Dimension(130,45));
        bSave.setPreferredSize(new Dimension(130,45));
        panButton.add(bSave);
        panButton.add(bCancel);

        JPanel panCentre=new JPanel();
        panCentre.setPreferredSize(new Dimension(700,175));
        Dimension dimensionLabel=new Dimension(290,50);
        Dimension dimForm=new Dimension(320,50);
        lId=new JLabel("Id");
        lId.setPreferredSize(dimensionLabel);
        lFullname=new JLabel("Fullname");
        lFullname.setBackground(Color.YELLOW);
        lFullname.setPreferredSize(dimensionLabel);

        lUsername=new JLabel("username");
        lUsername.setBackground(Color.YELLOW);
        lUsername.setPreferredSize(dimensionLabel);

        lDate= new JLabel("2000-2010");
        lDate.setPreferredSize( dimensionLabel);
        lDate.setBackground(Color.LIGHT_GRAY);

        lActivite=new JLabel("Activite");
        lActivite.setBackground(Color.WHITE);
        lActivite.setPreferredSize(dimensionLabel);

        lContry=new JLabel("Spain");
        lContry.setPreferredSize(dimensionLabel);
        lContry.setBackground(Color.LIGHT_GRAY);

        lRole=new JLabel("admin");
        lRole.setBackground(Color.LIGHT_GRAY);
        lRole.setPreferredSize(dimensionLabel);

        tID=new JTextField("1");
        tID.setPreferredSize(dimForm);
        tID.setBackground(Color.LIGHT_GRAY);

        tUsername=new JTextField("pablo");
        tUsername.setBackground(Color.YELLOW);
        tUsername.setPreferredSize(dimForm);

        tFullname=new JTextArea("pablo picasso");
        tFullname.setBackground(Color.YELLOW);
        tFullname.setPreferredSize(dimForm);

        tDate=new JTextField("1990-1997");
        tDate.setPreferredSize(dimForm);
        tDate.setBackground(Color.WHITE);

        cActif=new JCheckBox();
        cActif.setPreferredSize(dimForm);

        tContry=new JTextField("Spain");
        tContry.setPreferredSize(dimForm);
        tContry.setBackground(Color.LIGHT_GRAY);

        cRole=new JComboBox();
        cRole.addItem("admis");
        cRole.addItem(".user");
        cRole.setPreferredSize(dimForm);
        cRole.setBackground(Color.WHITE);


        panCentre.setLayout(new GridLayout(7,2));
        panCentre.add(lId);
        panCentre.add(tID);
        panCentre.add(lUsername);
        panCentre.add(tUsername);
        panCentre.add(lFullname);
        panCentre.add(tFullname);
        panCentre.add(lDate);
        panCentre.add(tDate);
        panCentre.add(lActivite);
        panCentre.add(cActif);
        panCentre.add(lContry);
        panCentre.add(tContry);
        panCentre.add(lRole);
        panCentre.add(cRole);
        container.add(panCentre);

    }






}







