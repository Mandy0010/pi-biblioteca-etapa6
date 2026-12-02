import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

/**
 * VERSÃO LEGADA (desktop Swing) - mantida apenas como "antes" da refatoração.
 * Tudo está misturado em uma única classe: interface, regras de negócio e dados.
 */
public class TelaBiblioteca extends JFrame {

    // dados globais estáticos: livros {id, titulo, autor, disp}, usuarios {id, nome, tipo},
    // emp {idLivro, idUsuario, dataEmp, dataPrevista, dataDev}
    static ArrayList<String[]> livros = new ArrayList<>();
    static ArrayList<String[]> usuarios = new ArrayList<>();
    static ArrayList<String[]> emp = new ArrayList<>();

    JTextField t1 = new JTextField(10);
    JTextField t2 = new JTextField(10);
    JTextField t3 = new JTextField(10);
    JTextArea out = new JTextArea(10, 40);

    public TelaBiblioteca() {
        super("Biblioteca");
        setLayout(new FlowLayout());
        JButton b1 = new JButton("Cadastrar livro");
        JButton b2 = new JButton("Cadastrar usuario");
        JButton b3 = new JButton("Emprestar");
        JButton b4 = new JButton("Devolver");
        add(new JLabel("Campo 1:")); add(t1);
        add(new JLabel("Campo 2:")); add(t2);
        add(new JLabel("Campo 3:")); add(t3);
        add(b1); add(b2); add(b3); add(b4);
        add(new JScrollPane(out));

        b1.addActionListener(e -> {
            String[] l = new String[4];
            l[0] = t1.getText(); l[1] = t2.getText(); l[2] = t3.getText(); l[3] = "S";
            if (l[0].equals("") || l[1].equals("")) {
                out.append("Erro: dados invalidos\n");
            } else {
                livros.add(l);
                out.append("Livro cadastrado\n");
            }
        });

        b2.addActionListener(e -> {
            String[] u = new String[3];
            u[0] = t1.getText(); u[1] = t2.getText(); u[2] = t3.getText();
            if (u[0].equals("") || u[1].equals("")) {
                out.append("Erro: dados invalidos\n");
            } else if (!u[2].equals("A") && !u[2].equals("P")) {
                out.append("Erro: tipo invalido\n");
            } else {
                usuarios.add(u);
                out.append("Usuario cadastrado\n");
            }
        });

        b3.addActionListener(e -> {
            String idL = t1.getText();
            String idU = t2.getText();
            String[] livro = null;
            String[] user = null;
            for (String[] l : livros) { if (l[0].equals(idL)) livro = l; }
            for (String[] u : usuarios) { if (u[0].equals(idU)) user = u; }
            if (livro == null || user == null) {
                out.append("Erro: livro ou usuario nao existe\n");
                return;
            }
            if (livro[3].equals("N")) {
                out.append("Erro: livro indisponivel\n");
                return;
            }
            int qtd = 0;
            for (String[] x : emp) { if (x[1].equals(idU) && x[4] == null) qtd++; }
            if (user[2].equals("A") && qtd >= 3) {
                out.append("Erro: limite de emprestimos\n");
                return;
            } else if (user[2].equals("P") && qtd >= 5) {
                out.append("Erro: limite de emprestimos\n");
                return;
            }
            int prazo;
            if (user[2].equals("A")) prazo = 7; else prazo = 15;
            LocalDate hoje = LocalDate.now();
            emp.add(new String[]{idL, idU, hoje.toString(), hoje.plusDays(prazo).toString(), null});
            livro[3] = "N";
            out.append("Emprestado. Devolver ate " + hoje.plusDays(prazo) + "\n");
        });

        b4.addActionListener(e -> {
            String idL = t1.getText();
            String[] x = null;
            for (String[] y : emp) { if (y[0].equals(idL) && y[4] == null) x = y; }
            if (x == null) {
                out.append("Erro: emprestimo nao encontrado\n");
                return;
            }
            LocalDate hoje = LocalDate.now();
            long d = ChronoUnit.DAYS.between(LocalDate.parse(x[3]), hoje);
            double multa = 0;
            String tipo = "";
            for (String[] u : usuarios) { if (u[0].equals(x[1])) tipo = u[2]; }
            if (d > 0) {
                if (tipo.equals("A")) {
                    multa = d * 1.0;
                    if (multa > 20) multa = 20;
                } else {
                    multa = d * 0.5;
                    if (multa > 10) multa = 10;
                }
            }
            x[4] = hoje.toString();
            for (String[] l : livros) { if (l[0].equals(idL)) l[3] = "S"; }
            out.append("Devolvido. Multa: R$ " + multa + "\n");
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaBiblioteca().setVisible(true));
    }
}
