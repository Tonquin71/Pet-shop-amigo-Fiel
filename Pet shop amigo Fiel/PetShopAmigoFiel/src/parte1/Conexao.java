
package parte1;

import java.sql.Connection;
import java.sql.DriverManager;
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
    }public static void criarTabelas() {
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
}