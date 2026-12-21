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
        String sqlAnimais = "CREATE TABLE IF NOT EXISTS animais("
        		+ "id INTEGER PRIMARY KEY AUTOINCREMENT, "
        		+ "nome TEXT, especie TEXT, raca TEXT, "
        		+ " idade INTEGER, peso REAL, cliente_id INTEGER)";
        String sqlServicos = "CREATE TABLE IF NOT EXISTS servicos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nome_animal TEXT, tipo TEXT, data TEXT, "
                + "valor REAL, cliente_id INTEGER)";
        String sqlHospedagens = "CREATE TABLE IF NOT EXISTS hospedagens ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nome_animal TEXT, nome_cliente TEXT, idade INTEGER, "
                + "dias INTEGER, data_inicio TEXT, cliente_id INTEGER)";
        try {
            Connection conexao = conectar();
            Statement stmt = conexao.createStatement();
            stmt.execute(sql);
            stmt.execute(sqlAnimais);
            stmt.execute(sqlServicos);
            stmt.execute(sqlHospedagens);
            System.out.println("Tabela clientes pronta!");
        } catch (SQLException e) {
            System.out.println("Erro ao criar tabela: " + e.getMessage());
        }
    }

    public static int salvarCliente(String nome, String telefone) {
        String sql = "INSERT INTO clientes (nome, telefone) VALUES (?, ?)";
        try {
            Connection conexao = conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, nome);
            stmt.setString(2, telefone);
            stmt.executeUpdate();
            System.out.println("Cliente salvo no banco de dados!");
            ResultSet chaves = stmt.getGeneratedKeys();
            if (chaves.next()) {
                return chaves.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao salvar cliente: " + e.getMessage());
        }
        return -1;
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
    
    public static void salvarAnimal(String nome, String especie,
    		String raca, int idade, double peso, int clienteId) {
    String sql = "INSERT INTO animais(nome, especie, raca, idade, peso, cliente_id) VALUES (?, ?, ?, ?, ?, ?)";
    try {
        Connection conexao = conectar();
        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setString(1, nome);
        stmt.setString(2, especie);
        stmt.setString(3, raca);
        stmt.setInt(4, idade);
        stmt.setDouble(5, peso);
        stmt.setInt(6, clienteId);
        stmt.executeUpdate();
        System.out.println("Animal salvo no banco de dados!");
        } catch (SQLException e) {
            System.out.println("Erro ao salvar animal: " + e.getMessage());
        }
    }
    
    public static void listarAnimaisDoCliente(int clienteId) {
        String sql = "SELECT * FROM animais WHERE cliente_id = ?";
        try {
            Connection conexao = conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, clienteId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("nome") + " - " + rs.getString("especie") + " - " + rs.getString("raca"));
            }
            } catch (SQLException e) {
                System.out.println("Erro ao listar animais: " + e.getMessage());
            }
}
    
    public static void salvarServico(String nomeAnimal, String tipo, String data, double valor, int clienteId) {
        String sql = "INSERT INTO servicos (nome_animal, tipo, data, valor, cliente_id) VALUES (?, ?, ?, ?, ?)";
        try {
            Connection conexao = conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, nomeAnimal);
            stmt.setString(2, tipo);
            stmt.setString(3, data);
            stmt.setDouble(4, valor);
            stmt.setInt(5, clienteId);
            stmt.executeUpdate();
            System.out.println("Servico salvo no banco de dados!");
        } catch (SQLException e) {
            System.out.println("Erro ao salvar servico: " + e.getMessage());
        }
    }
    
    public static void salvarHospedagem(String nomeAnimal, String nomeCliente, int idade, int dias, String dataInicio, int clienteId) {
        String sql = "INSERT INTO hospedagens (nome_animal, nome_cliente, idade, dias, data_inicio, cliente_id) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            Connection conexao = conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setString(1, nomeAnimal);
            stmt.setString(2, nomeCliente);
            stmt.setInt(3, idade);
            stmt.setInt(4, dias);
            stmt.setString(5, dataInicio);
            stmt.setInt(6, clienteId);
            stmt.executeUpdate();
            System.out.println("Hospedagem salva no banco de dados!");
        } catch (SQLException e) {
            System.out.println("Erro ao salvar hospedagem: " + e.getMessage());
        }
    }
    
    public static void listarServicosDoCliente(int clienteId) {
        String sql = "SELECT * FROM servicos WHERE cliente_id = ?";
        try {
            Connection conexao = conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, clienteId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("nome_animal") + " - " + rs.getString("tipo") + " - " + rs.getString("data") + " - R$ " + rs.getDouble("valor"));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar servicos: " + e.getMessage());
        }
    }
    public static void listarHospedagensDoCliente(int clienteId) {
        String sql = "SELECT * FROM hospedagens WHERE cliente_id = ?";
        try {
            Connection conexao = conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, clienteId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("nome_animal") + " - " + rs.getInt("dias") + " dias - inicio " + rs.getString("data_inicio"));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar hospedagens: " + e.getMessage());
        }
    }
}

