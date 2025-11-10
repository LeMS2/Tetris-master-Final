package main;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable {

    public static final int WIDTH = 1280;
    public static final int HEIGHT = 720;
    final int FPS = 60;

    private Thread gameThread;
    private PlayManager pm;
    public static Sound music = new Sound();
    public static Sound se = new Sound();

    // 🔹 Dados do jogador
    private String playerName;
    private String playerEmail;
    private int playerAge;

    // 🔹 Botões
    private JButton btnReiniciar;
    private JButton btnMenuPrincipal;
    private JButton btnToggleMusic;

    // 🔹 Estado da música
    private boolean musicPlaying = true;

    // 🔸 Construtor que recebe os dados do jogador
    public GamePanel(String name, String email, int age) {
        this.playerName = name;
        this.playerEmail = email;
        this.playerAge = age;

        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(Color.black);
        this.setLayout(null);
        this.addKeyListener(new KeyHandler());
        this.setFocusable(true);

        // 🔹 Passa os dados do jogador pro PlayManager
        pm = new PlayManager(name, email, age);

        // 🔸 BOTÃO REINICIAR
        btnReiniciar = new JButton("Reiniciar");
        btnReiniciar.setBounds(20, 10, 160, 40);
        estilizarBotao(btnReiniciar);
        btnReiniciar.addActionListener(e -> {
            pm.resetGame();
            requestFocusInWindow();
            repaint();
        });
        adicionarFocoAoClicar(btnReiniciar);
        this.add(btnReiniciar);

        // 🔸 BOTÃO MENU PRINCIPAL
        btnMenuPrincipal = new JButton("Menu Principal");
        btnMenuPrincipal.setBounds(20, 60, 160, 40);
        estilizarBotao(btnMenuPrincipal);
        btnMenuPrincipal.addActionListener(e -> {
            stopGame(); // ✅ encerra a thread e música
            SwingUtilities.getWindowAncestor(this).dispose();
            new PrincipalMenu(playerName, playerEmail, playerAge);
        });
        adicionarFocoAoClicar(btnMenuPrincipal);
        this.add(btnMenuPrincipal);

        // 🔸 BOTÃO LIGAR/DESLIGAR MÚSICA
        btnToggleMusic = new JButton("Música: ON");
        btnToggleMusic.setBounds(20, 110, 160, 40);
        estilizarBotao(btnToggleMusic);
        btnToggleMusic.addActionListener(e -> toggleMusic());
        adicionarFocoAoClicar(btnToggleMusic);
        this.add(btnToggleMusic);
    }

    // 🔹 Alterna a música
    private void toggleMusic() {
        if (musicPlaying) {
            music.stop();
            btnToggleMusic.setText("Música: OFF");
        } else {
            music.play(0, true);
            music.loop();
            btnToggleMusic.setText("Música: ON");
        }
        musicPlaying = !musicPlaying;
    }

    // 🔹 Encerra o jogo e para a música
    public void stopGame() {
        if (gameThread != null) {
            Thread temp = gameThread;
            gameThread = null;
            temp.interrupt();
        }
        music.stop();
    }

    // 🔹 Estiliza botões (reutilizável)
    private void estilizarBotao(JButton botao) {
        botao.setFocusPainted(false);
        botao.setBackground(new Color(50, 50, 50));
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Courier New", Font.BOLD, 16));
        botao.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));
        botao.setOpaque(true);
    }

    // 🔹 Faz o painel recuperar foco após clicar em qualquer botão
    private void adicionarFocoAoClicar(JButton botao) {
        botao.addActionListener(e -> requestFocusInWindow());
    }

    // 🔹 Inicia o loop do jogo
    public void launchGame() {
        gameThread = new Thread(this);
        gameThread.start();

        music.play(0, true);
        music.loop();
    }

    @Override
    public void run() {
        try {
            double drawInterval = 1000000000 / FPS;
            double delta = 0;
            long lastTime = System.nanoTime();
            long currentTime;

            while (Thread.currentThread() == gameThread) {
                currentTime = System.nanoTime();
                delta += (currentTime - lastTime) / drawInterval;
                lastTime = currentTime;

                if (delta >= 1) {
                    update();
                    repaint();
                    delta--;
                }
            }
        } catch (Exception ignored) {
        }
    }

    private void update() {
        if (!KeyHandler.pausePressed && !pm.gameOver) {
            pm.update();
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        pm.draw(g2);
    }
}
