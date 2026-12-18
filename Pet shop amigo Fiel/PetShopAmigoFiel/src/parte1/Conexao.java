package parte1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {

    public static Connection conectar() {
        String url = "jdbc:sqlite:petshop.db";
        try {
            Connection conexao = DriverManager.getConnection(url);
            System.out.println("Banco de dados conectado!");
            return conexao;
        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
            return null;
        }
    }

    public static void criarTabelas() {
        String sql = "CREATE TABLE IF NOT EXISTS clientes ("
                   + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                   + "nome TEXT, telefone TEXT)";
        try {
            Connection conexao = conectar();
            Statement stmt = conexao.createStatement();
            stmt.execute(sql);
            System.out.println("Tabela clientes pronta!");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }

    public static void salvarCliente(String nome, String telefone) {
        String sql = "INSERT INTO clientes (nome, telefone) VALUES (?, ?)";
        try {
            Connection conexao = conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, nome);
            stmt.setString(2, telefone);
            stmt.executeUpdate();
            System.out.println("Cliente salvo no banco de dados!");
        } catch (SQLException e) {
            System.out.println("Erro ao salvar cliente: " + e.getMessage());
        }
    }

    public static void listarClientes() {
        String sql = "SELECT * FROM clientes";
        try {
            Connection conexao = conectar();
            Statement stmt = conexao.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("nome") + " - " + rs.getString("telefone"));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar clientes: " + e.getMessage());
        }
    }
}