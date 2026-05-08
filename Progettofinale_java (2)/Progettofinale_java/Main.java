import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;

public class Main extends JFrame {
    
    private List<Utente> listaUtenti = new ArrayList<>();
    private List<Partita> listaPartite = new ArrayList<>();
    private Map<Partita, List<Posto>> mappaPosti = new HashMap<>();
    private Utente utenteLoggato = null;

    public Main() {
        inizializzaDati();
        mostraLogin();
    }

    private void inizializzaDati() {
        String[] squadre = {"Inter", "Milan", "Napoli", "Roma", "Lazio", "Torino"};
        for (int i = 0; i < squadre.length; i++) {
            Partita p = new Partita(i, "2026", "Juventus", squadre[i]);
            listaPartite.add(p);

            List<Posto> posti = new ArrayList<>();
            String[] settori = {"Tribuna", "Curva Nord", "Curva Sud"};
            for (String s : settori) {
                for (int n = 1; n <= 10; n++) {
                    posti.add(new Posto(n, s));
                }
            }
            mappaPosti.put(p, posti);
        }
    }

    public void mostraLogin() {
        setTitle("Login Stadium");
        getContentPane().removeAll();
        setLayout(new GridLayout(5, 2, 10, 10));
        getContentPane().setBackground(Color.WHITE);

        JTextField campoEmail = new JTextField();
        JPasswordField campoPass = new JPasswordField();
        JButton btnLogin = new JButton("ACCEDI");
        JButton btnReg = new JButton("REGISTRATI");

        // Stile semplice ma d'impatto
        btnLogin.setBackground(Color.BLACK);
        btnLogin.setForeground(Color.WHITE);

        add(new JLabel("  Email:")); add(campoEmail);
        add(new JLabel("  Password:")); add(campoPass);
        add(new JLabel("")); add(new JLabel(""));
        add(btnLogin); add(btnReg);

        btnReg.addActionListener(e -> {
            JTextField nomeField = new JTextField(10);
            JTextField emailField = new JTextField(10);
            JPasswordField passwordField = new JPasswordField(10);
            JPanel panel = new JPanel(new GridLayout(3, 1, 5, 5));
            panel.add(new JLabel("Nome: "));
            panel.add(nomeField);
            panel.add(new JLabel("Email: "));
            panel.add(emailField);
            panel.add(new JLabel("Password: "));
            panel.add(passwordField);
            int result;
            //do while così la finestra viene aperta continuamente anche se c'è un errore
            do { 
                result = JOptionPane.showConfirmDialog(null, panel, "Inserisci le credenziali", JOptionPane.OK_CANCEL_OPTION);
                //Controlla se (in ordine) l'email NON contiene la chiocciola e NON stato cliccato "cancel" nella finestra di popup, poi se i campi di testo sono vuoti e NON è stato cliccato "cancel" nella finestra di popup
                if((!emailField.getText().contains("@")) && !(result == JOptionPane.CANCEL_OPTION) && !(emailField.getText().isEmpty() || nomeField.getText().isEmpty() || new String(passwordField.getPassword()).isEmpty()) && !(result == JOptionPane.CANCEL_OPTION)){
                    JOptionPane.showConfirmDialog(null, "Non è stato inserito un indirizzo email valido!", "Errore!", JOptionPane.OK_CANCEL_OPTION);
                }
                //Controlla se (in ordine) i campi di testo sono vuoti e NON è stato cliccato "cancel" nella finestra di popup
                if((emailField.getText().isEmpty() || nomeField.getText().isEmpty() || new String(passwordField.getPassword()).isEmpty()) && !(result == JOptionPane.CANCEL_OPTION)){
                    JOptionPane.showConfirmDialog(null, "Uno dei campi è vuoto!", "Errore!", JOptionPane.OK_CANCEL_OPTION);
                }
            } while ((!emailField.getText().contains("@")) && !(result == JOptionPane.CANCEL_OPTION) || ((emailField.getText().isEmpty() || nomeField.getText().isEmpty() || new String(passwordField.getPassword()).isEmpty()) && !(result == JOptionPane.CANCEL_OPTION)));
            
            if(result == JOptionPane.OK_OPTION){
                String nome = nomeField.getText();
                String email = emailField.getText();
                String password = new String(passwordField.getPassword());
                listaUtenti.add(new Utente(listaUtenti.size(), nome, email, password));
            }
        });

        btnLogin.addActionListener(e -> {
            for (Utente u : listaUtenti) {
                if (u.getEmail().equals(campoEmail.getText()) && u.getPassword().equals(new String(campoPass.getPassword()))) {
                    utenteLoggato = u;
                    mostraPartite();
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Errore!");
        });

        setSize(350, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        revalidate();
    }

    public void mostraPartite() {
        setTitle("Partite Juventus");
        getContentPane().removeAll();
        setLayout(new BorderLayout());

        DefaultListModel<Partita> model = new DefaultListModel<>();
        for (Partita p : listaPartite) model.addElement(p);
        JList<Partita> listaGiu = new JList<>(model);
        
        JButton btnVai = new JButton("SCEGLI POSTO");
        btnVai.setBackground(Color.BLACK);
        btnVai.setForeground(Color.WHITE);

        btnVai.addActionListener(e -> {
            if (listaGiu.getSelectedValue() != null) mostraMappa(listaGiu.getSelectedValue());
        });

        add(new JLabel("  Seleziona la partita:", JLabel.CENTER), BorderLayout.NORTH);
        add(new JScrollPane(listaGiu), BorderLayout.CENTER);
        add(btnVai, BorderLayout.SOUTH);

        setSize(400, 400);
        revalidate();
    }

    public void mostraMappa(Partita p) {
        setTitle("Mappa Posti");
        getContentPane().removeAll();
        setLayout(new BorderLayout());

        // Griglia con 5 colonne
        JPanel griglia = new JPanel(new GridLayout(0, 5, 5, 5));
        griglia.setBackground(Color.WHITE);

        for (Posto post : mappaPosti.get(p)) {
            JButton b = new JButton(post.getSettore().substring(0,1) + post.getNumero());
            
            if (post.isDisponibile()) {
                b.setBackground(Color.GREEN);
                b.addActionListener(e -> {
                    post.setDisponibile(false);
                    JOptionPane.showMessageDialog(this, "Acquistato!");
                    mostraPartite();
                });
            } else {
                b.setBackground(Color.RED);
                b.setEnabled(false);
            }
            griglia.add(b);
        }

        JButton btnIndietro = new JButton("TORNA INDIETRO");
        btnIndietro.addActionListener(e -> mostraPartite());

        add(new JLabel("Posti per " + p, JLabel.CENTER), BorderLayout.NORTH);
        add(new JScrollPane(griglia), BorderLayout.CENTER);
        add(btnIndietro, BorderLayout.SOUTH);

        setSize(500, 500);
        revalidate();
    }

    public static void main(String[] args) {
        new Main();
    }
}