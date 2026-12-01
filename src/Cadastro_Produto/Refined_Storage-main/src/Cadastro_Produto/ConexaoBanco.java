package Cadastro_Produto;
import java.sql.Connection;
import java.sql.DriverManager;

public class ConexaoBanco {
    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/refined_storage";
            String user = "root";
            String password = "";
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            throw new RuntimeException("Erro na conexão: " + e.getMessage());
        }
    }
}