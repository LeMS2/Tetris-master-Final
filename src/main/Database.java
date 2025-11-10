package main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    private static final String URL = "jdbc:sqlite:C:/Users/Bruno/OneDrive/Documents/Tetris2/Tetris-master/tetris.db";

    public static Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);
            // Mensagem só para testar a conexão
            // System.out.println("Conectado ao banco de dados SQLite!");
        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
        }
        return conn;
    }
}

// C:\Users\Bruno\OneDrive\Documents\Tetris2\Tetris-master\tetris.db
