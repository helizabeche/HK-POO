package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ExpedicaoDAO {

    public void criarTabela() {
        String sql = """
                CREATE TABLE IF NOT EXISTS expedicoes (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    guerreiro TEXT NOT NULL,
                    pontuacao INTEGER NOT NULL,
                    resultado TEXT NOT NULL
                )
                """;

        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement()) {

            stmt.execute(sql);

        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }

    public void salvar(String guerreiro, int pontuacao, String resultado) {
        String sql = "INSERT INTO expedicoes (guerreiro, pontuacao, resultado) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, guerreiro);
            pstmt.setInt(2, pontuacao);
            pstmt.setString(3, resultado);

            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao salvar expedição: " + e.getMessage());
        }
    }
    public List<String> listarRanking() {
        List<String> ranking = new ArrayList<>();
        String sql = "SELECT guerreiro, pontuacao, resultado FROM expedicoes ORDER BY pontuacao DESC, id ASC";

        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            int posicao = 1;
            while (rs.next()) {
                String guerreiro = rs.getString("guerreiro");
                int pontuacao = rs.getInt("pontuacao");
                String resultado = rs.getString("resultado");

                String linha = posicao + "º | " + guerreiro + " | " + pontuacao + " pts | " + resultado;
                ranking.add(linha);
                posicao++;
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar ranking: " + e.getMessage());
        }

        return ranking;
    }

}