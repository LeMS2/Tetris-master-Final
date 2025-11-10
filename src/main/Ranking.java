package main;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class Ranking extends JFrame {

    public Ranking() {
        setTitle("Ranking dos Jogadores");
        setSize(420, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setIconImage(new ImageIcon("C:/Users/Bruno/OneDrive/Documents/Tetris2/Tetris-master/assets/tetris.png").getImage());

        // Painel com gradiente igual ao menu principal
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
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Título
        JLabel titulo = new JLabel("Ranking dos Jogadores", SwingConstants.CENTER);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(titulo, BorderLayout.NORTH);

        // Modelo da tabela
        DefaultTableModel model = new DefaultTableModel(new Object[]{"Posição", "Nome", "Pontuação", "Nível"}, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0) return ImageIcon.class;
                return super.getColumnClass(columnIndex);
            }
        };

        JTable tabela = new JTable(model);
        tabela.setBackground(new Color(30, 30, 30));
        tabela.setForeground(Color.WHITE);
        tabela.setFont(new Font("Arial", Font.PLAIN, 14));
        tabela.setRowHeight(48);
        tabela.setGridColor(new Color(70, 70, 70));
        tabela.setShowVerticalLines(false);
        tabela.setShowHorizontalLines(true);

        // Cabeçalho
        tabela.getTableHeader().setBackground(new Color(60, 60, 60));
        tabela.getTableHeader().setForeground(Color.WHITE);
        tabela.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        // Renderizador personalizado (fundo e alinhamento)
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(CENTER);
                setFont(new Font("Arial", Font.PLAIN, 14));
                if (!(value instanceof ImageIcon)) setForeground(Color.WHITE);

                // Fundo das linhas
                if (row == 0) c.setBackground(new Color(60, 45, 0));
                else if (row == 1) c.setBackground(new Color(45, 45, 45));
                else if (row == 2) c.setBackground(new Color(50, 35, 20));
                else c.setBackground(new Color(30, 30, 30));
                return c;
            }
        };

        tabela.setDefaultRenderer(Object.class, cellRenderer);

        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 1));
        panel.add(scrollPane, BorderLayout.CENTER);

        // Botão fechar
        JButton fecharBtn = new JButton("Fechar");
        fecharBtn.setBackground(new Color(60, 60, 60));
        fecharBtn.setForeground(Color.WHITE);
        fecharBtn.setFont(new Font("Arial", Font.BOLD, 13));
        fecharBtn.setFocusPainted(false);
        fecharBtn.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        fecharBtn.addActionListener(e -> dispose());
        panel.add(fecharBtn, BorderLayout.SOUTH);

        // Carregar dados do banco
        carregarRanking(model);

        add(panel);
        setVisible(true);
    }

    private void carregarRanking(DefaultTableModel model) {
        String sql = "SELECT nome, pontuacao, nivel FROM jogadores ORDER BY pontuacao DESC LIMIT 10";

        ImageIcon primeiroIcon = new ImageIcon("C:/Users/Bruno/OneDrive/Documents/Tetris2/Tetris-master/assets/primeiro.png");
        ImageIcon segundoIcon = new ImageIcon("C:/Users/Bruno/OneDrive/Documents/Tetris2/Tetris-master/assets/segundo.png");
        ImageIcon terceiroIcon = new ImageIcon("C:/Users/Bruno/OneDrive/Documents/Tetris2/Tetris-master/assets/terceiro.png");

        // Redimensionar as imagens
        primeiroIcon = new ImageIcon(primeiroIcon.getImage().getScaledInstance(36, 36, Image.SCALE_SMOOTH));
        segundoIcon = new ImageIcon(segundoIcon.getImage().getScaledInstance(36, 36, Image.SCALE_SMOOTH));
        terceiroIcon = new ImageIcon(terceiroIcon.getImage().getScaledInstance(36, 36, Image.SCALE_SMOOTH));

        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            int posicao = 1;
            while (rs.next()) {
                String nome = rs.getString("nome");
                int pontuacao = rs.getInt("pontuacao");
                int nivel = rs.getInt("nivel");

                Object posicaoObj = switch (posicao) {
                    case 1 -> primeiroIcon;
                    case 2 -> segundoIcon;
                    case 3 -> terceiroIcon;
                    default -> String.valueOf(posicao);
                };

                model.addRow(new Object[]{posicaoObj, nome, pontuacao, nivel});
                posicao++;
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar ranking:\n" + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Ranking::new);
    }
}
