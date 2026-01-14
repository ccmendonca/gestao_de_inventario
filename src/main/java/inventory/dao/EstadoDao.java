package inventory.dao;

import inventory.connection.DBConnection;
import inventory.modelo.EstadoConservacao;
import jakarta.enterprise.context.ApplicationScoped;
import java.lang.invoke.MethodHandles;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @claudiomendonca
 */
@ApplicationScoped
public class EstadoDao {

    private Logger LOG = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());
    private String INSERT = "insert into estadoconservacao (codigo, descricao_estado) values (?,?)";
    private String UPDATE = "update estadoconservacao set codigo = ?, descricao = ? where codigo = ?";
    private String DELETE = "delete from estadoconsevacao where codigo = ?";
    private String SELECT_ALL = "select * from estadoconsevacao";
    private String SELECT_BY_ID = "select * from estadoconsevacao where codigo = ?";
    private String SELECT_BY_NAME = "select * from estadoconsevacao where codigo = ? OR descricao = ?";

    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    Boolean verifique = false;

    public void dados(EstadoConservacao estadoConservacao, ResultSet rs) {
        try {
            estadoConservacao.setId(rs.getInt("codigo"));
            estadoConservacao.setDescricao(rs.getString("descricao_estado"));
        } catch (SQLException e) {
        }
    }

    public boolean guardar(EstadoConservacao estado) {

        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareStatement(INSERT);
            ps.setInt(1, estado.getId());
            ps.setString(3, estado.getDescricao());

            int execute = ps.executeUpdate();
            if (execute > 0) {
                System.out.println("Dados inseridos com sucesso!" + ps.getUpdateCount());
            }
            return verifique;
        } catch (SQLException e) {
            String infor = e.getLocalizedMessage();
            LOG.log(Level.SEVERE, e, () -> "Erro de inserção de dados {0} " + infor);
            return false;
        }
    }

    public boolean atualizar(EstadoConservacao estado) {

        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareStatement(UPDATE);
            ps.setInt(1, estado.getId());
            ps.setString(2, estado.getDescricao());

            int execute = ps.executeUpdate();
            if (execute > 0) {
                System.out.println("Dados atualizados com sucesso!" + ps.getUpdateCount());
                verifique = true;
            }
            return verifique;

        } catch (SQLException e) {
            String infor = e.getLocalizedMessage();
            LOG.log(Level.SEVERE, e, () -> "Erro ao atualizar: {0}" + infor);
            return false;
        }
    }

    public List<EstadoConservacao> buscarTudo() {
        List<EstadoConservacao> estados = new ArrayList<>();
        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareCall(SELECT_ALL);
            rs = ps.executeQuery();
            while (rs.next()) {
                EstadoConservacao estado = new EstadoConservacao();
                dados(estado, rs);
                estados.add(estado);
            }
        } catch (SQLException e) {
            String infor = e.getLocalizedMessage();
            LOG.log(Level.SEVERE, e, () -> "Erro ao carregar dados" + infor);
        }
        return estados;
    }

    public List<EstadoConservacao> buscarPorId(Integer valor){
        List<EstadoConservacao> estados = new ArrayList<>();
        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareStatement(SELECT_BY_ID);
            ps.setInt(1, valor);
            rs = ps.executeQuery();
            while (rs.next()) {
                EstadoConservacao estado = new EstadoConservacao();
                dados(estado, rs);
                estados.add(estado);
            }
        } catch (SQLException e) {
            String infor = e.getLocalizedMessage();
            LOG.log(Level.SEVERE, e, () -> "Erro ao carregar dados" + infor);
        }
        return estados;
    }
}
