import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ToDoList extends JFrame {
    private JPanel panelListe;
    private JTextField champTache;
    private ArrayList<JCheckBox>taches;

    //constructeur
    public ToDoList(){
        this.setTitle("To Do List");
        this.setSize(500,400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());

        champTache = new JTextField(20);
        JButton boutonAjouter = new JButton("Add Task");
        boutonAjouter.setBackground(Color.GREEN);
        boutonAjouter.setForeground(Color.WHITE);
        JPanel panneauHaut = new JPanel();
        panneauHaut.add(champTache);
        panneauHaut.add(boutonAjouter);

        panelListe = new JPanel();
        panelListe.setLayout(new BoxLayout(panelListe,BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(panelListe);

        taches = new ArrayList<>();
        boutonAjouter.addActionListener(e -> ajouterTache(champTache.getText()));
        this.add(panneauHaut,BorderLayout.NORTH);
        this.add(scrollPane,BorderLayout.CENTER);
    }

    private void ajouterTache(String texte) {

        if(texte.isEmpty())
            return;

        JPanel ligne = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JCheckBox checkBox = new JCheckBox(texte);
        JButton boutonEdit = new JButton("Edit");
        JButton boutonSupprimer = new JButton("Delete");
        boutonSupprimer.setBackground(Color.RED);
        boutonEdit.setBackground(Color.BLUE);
        boutonEdit.setForeground(Color.BLUE);
        boutonEdit.setPreferredSize(new Dimension(80,30));
        boutonSupprimer.setForeground(Color.WHITE);
        boutonSupprimer.addActionListener(e -> {
            panelListe.remove(ligne);
            panelListe.revalidate();
            panelListe.repaint();
        });
        boutonEdit.addActionListener(e -> {
            String nouveauTexte = JOptionPane.showInputDialog(this,"Edit task",checkBox.getText());
            if(nouveauTexte!=null&&! nouveauTexte.isEmpty()){
                checkBox.setText(nouveauTexte);
            }
        });
        ligne.add(checkBox);
        ligne.add(boutonSupprimer);
        ligne.add(boutonEdit);
        panelListe.add(ligne);
        panelListe.revalidate();
        champTache.setText("");
        }
    }

