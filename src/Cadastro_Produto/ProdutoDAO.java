package Cadastro_Produto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    private Connection conn;

    public ProdutoDAO() {
        conn = ConexaoBanco.getConnection();
    }

    public void salvar(Produto p) {
        String sql = "INSERT INTO produto (nome, marca, modelo, categoria, tags, preco, precoPromocional, " +
                "estoque, codigoBarras, descricao, peso, tipoEmbalagem, dimensoes) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getMarca());
            stmt.setString(3, p.getModelo());
            stmt.setString(4, p.getCategoria());
            stmt.setString(5, p.getTags());
            stmt.setDouble(6, p.getPreco());
            stmt.setDouble(7, p.getPrecoPromocional());
            stmt.setInt(8, p.getEstoque());
            stmt.setString(9, p.getCodigoBarras());
            stmt.setString(10, p.getDescricao());
            stmt.setDouble(11, p.getPeso());
            stmt.setString(12, p.getTipoEmbalagem());
            stmt.setString(13, p.getDimensoes());
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Produto> listar() {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT * FROM produto";
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Produto p = new Produto();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setMarca(rs.getString("marca"));
                p.setModelo(rs.getString("modelo"));
                p.setCategoria(rs.getString("categoria"));
                p.setTags(rs.getString("tags"));
                p.setPreco(rs.getDouble("preco"));
                p.setPrecoPromocional(rs.getDouble("precoPromocional"));
                p.setEstoque(rs.getInt("estoque"));
                p.setCodigoBarras(rs.getString("codigoBarras"));
                p.setDescricao(rs.getString("descricao"));
                p.setPeso(rs.getDouble("peso"));
                p.setTipoEmbalagem(rs.getString("tipoEmbalagem"));
                p.setDimensoes(rs.getString("dimensoes"));
                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void atualizar(Produto p) {
        String sql = "UPDATE produto SET nome=?, preco=?, estoque=? WHERE id=?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, p.getNome());
            stmt.setDouble(2, p.getPreco());
            stmt.setInt(3, p.getEstoque());
            stmt.setInt(4, p.getId());
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM produto WHERE id=?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
