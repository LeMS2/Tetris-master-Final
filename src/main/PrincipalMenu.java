package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PrincipalMenu extends JFrame {

    private String nomeJogador;
    private String emailJogador;
    private int idadeJogador;

    public PrincipalMenu(String nomeJogador, String emailJogador, int idadeJogador) {
        this.nomeJogador = nomeJogador;
        this.emailJogador = emailJogador;
        this.idadeJogador = idadeJogador;

        setTitle("Menu Principal - Tetris");
        setIconImage(new ImageIcon("C:/Users/Bruno/OneDrive/Documents/Tetris2/Tetris-master/assets/tetris.png").getImage());
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Painel com gradiente preto/cinza
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(10, 10, 10);
                Color color2 = new Color(45, 45, 45);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        panel.setLayout(new GridLayout(4, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Título estilizado
        JLabel titulo = new JLabel("Bem-vindo, " + nomeJogador + "!", SwingConstants.CENTER);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Courier New", Font.BOLD, 18));

        // 🔹 Carregar e redimensionar ícones
        ImageIcon jogarIcon = redimensionarIcon("C:/Users/Bruno/OneDrive/Documents/Tetris2/Tetris-master/assets/jogar.png");
        ImageIcon rankingIcon = redimensionarIcon("C:/Users/Bruno/OneDrive/Documents/Tetris2/Tetris-master/assets/ranking.png");
        ImageIcon sairIcon = redimensionarIcon("C:/Users/Bruno/OneDrive/Documents/Tetris2/Tetris-master/assets/sair.png");

        // 🔹 Criar botões com ícones
        JButton jogarBtn = criarBotao("Jogar", jogarIcon);
        JButton rankingBtn = criarBotao("Ranking", rankingIcon);
        JButton sairBtn = criarBotao("Sair", sairIcon);

        panel.add(titulo);
        panel.add(jogarBtn);
        panel.add(rankingBtn);
        panel.add(sairBtn);

        add(panel);

        // Ações dos botões
        jogarBtn.addActionListener(e -> {
            dispose();
            abrirJogo();
        });

        rankingBtn.addActionListener(e -> new Ranking());

        sairBtn.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    // 🔹 Método para criar botões com ícone e estilo
    private JButton criarBotao(String texto, ImageIcon icone) {
        JButton botao = new JButton(texto, icone);
        botao.setBackground(new Color(60, 60, 60));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setFont(new Font("Courier New", Font.BOLD, 14));
        botao.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
        botao.setOpaque(true);
        botao.setHorizontalAlignment(SwingConstants.CENTER);
        botao.setHorizontalTextPosition(SwingConstants.RIGHT);
        botao.setVerticalTextPosition(SwingConstants.CENTER);
        botao.setIconTextGap(10);

        botao.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                botao.setBackground(new Color(90, 90, 90));
            }
            public void mouseExited(MouseEvent e) {
                botao.setBackground(new Color(60, 60, 60));
            }
        });

        return botao;
    }

    // 🔹 Redimensiona os ícones para 24x24 pixels
    private ImageIcon redimensionarIcon(String caminho) {
        ImageIcon icon = new ImageIcon(caminho);
        Image img = icon.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    private void abrirJogo() {
        JFrame janela = new JFrame("Tetris");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setResizable(false);
        janela.setIconImage(new ImageIcon("assets/tetris.png").getImage());

        GamePanel gp = new GamePanel(nomeJogador, emailJogador, idadeJogador);
        janela.add(gp);
        janela.pack();
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
        gp.launchGame();
    }

    // Teste rápido
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PrincipalMenu("Bruno", "bruno@email.com", 25));
    }
}
