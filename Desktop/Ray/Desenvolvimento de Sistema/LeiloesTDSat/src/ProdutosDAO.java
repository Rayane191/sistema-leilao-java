import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ProdutosDAO {

    Connection conn;
    PreparedStatement prep;
    ResultSet rs;

    // ============================
    // CADASTRAR PRODUTO
    // ============================
    public void cadastrarProduto(ProdutosDTO produto) {

        try {
            conn = Conexao.getConnection();

            String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";

            prep = conn.prepareStatement(sql);
            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus());

            prep.executeUpdate();

            JOptionPane.showMessageDialog(null,
                "Produto cadastrado com sucesso!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Erro ao cadastrar produto:\n" + e.getMessage());
        }
    }

    // ============================
    // LISTAR TODOS OS PRODUTOS
    // ============================
    public ArrayList<ProdutosDTO> listarProdutos() {

        ArrayList<ProdutosDTO> lista = new ArrayList<>();

        try {
            conn = Conexao.getConnection();

            String sql = "SELECT * FROM produtos";
            prep = conn.prepareStatement(sql);
            rs = prep.executeQuery();

            while (rs.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setValor(rs.getInt("valor"));
                produto.setStatus(rs.getString("status"));

                lista.add(produto);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Erro ao listar produtos:\n" + e.getMessage());
        }

        return lista;
    }

    // ============================
    // VENDER PRODUTO
    // ============================
    public void venderProduto(int idProduto) {

        try {
            conn = Conexao.getConnection();

            String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ?";
            prep = conn.prepareStatement(sql);
            prep.setInt(1, idProduto);

            prep.executeUpdate();

            JOptionPane.showMessageDialog(null,
                "Produto vendido com sucesso!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Erro ao vender produto:\n" + e.getMessage());
        }
    }

    // ============================
    // LISTAR PRODUTOS VENDIDOS
    // ============================
    public ArrayList<ProdutosDTO> listarProdutosVendidos() {

        ArrayList<ProdutosDTO> lista = new ArrayList<>();

        try {
            conn = Conexao.getConnection();

            String sql = "SELECT * FROM produtos WHERE status = 'Vendido'";
            prep = conn.prepareStatement(sql);
            rs = prep.executeQuery();

            while (rs.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setValor(rs.getInt("valor"));
                produto.setStatus(rs.getString("status"));

                lista.add(produto);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Erro ao listar produtos vendidos:\n" + e.getMessage());
        }

        return lista;
    }
}
