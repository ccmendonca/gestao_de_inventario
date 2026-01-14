package inventory.dao;

import inventory.connection.DBConnection;
import inventory.modelo.UnidadeMedida;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;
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
public class UnidadeDao {

    private Logger LOG = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());
    private String INSERT = "insert into unidademedida (codigo, descricao) values (?,?)";
    private String UPDATE = "update unidademedida set codigo = ?, descricao = ? where codigo = ?";
    private String DELETE = "delette from unidademedida where codigo = ?";
    private String SELECT_ALL = "select * from unidademedida";
    private String SELECT_BY_ID = "select * from unidademedida where codigo = ?";
    private String SELECT_BY_NAME = "select * from unidademedida where codigo = ? Or descricao = ?";

    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    Boolean verifique = false;

    public void dados(UnidadeMedida um, ResultSet rs) {
        try {
            um.setId(rs.getInt("codigo"));
            um.setDescricao(rs.getString("descricao"));
        } catch (SQLException e) {
            String infor = e.getLocalizedMessage();
            LOG.log(Level.SEVERE, e, () -> "Erro ao buscar dados:" + infor);

        }
    }

    @Dependent
    public Boolean guardar(UnidadeMedida unidade) {

        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareStatement(INSERT);
            ps.setInt(1, unidade.getId());
            ps.setString(2, unidade.getDescricao());

            int org = ps.executeUpdate();
            if (org > 0) {
                System.out.println("Dados inseridos com sucesso" + ps.getUpdateCount());
                verifique = true;
            }
            return verifique;

        } catch (SQLException e) {
            String infor = e.getLocalizedMessage();
            LOG.log(Level.SEVERE, () -> "Erro ao inserir dados: {0}" + infor);
            return false;
        }
    }

    public boolean atualizar(UnidadeMedida unidade) {

        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareStatement(UPDATE);
            ps.setInt(1, unidade.getId());
            ps.setString(2, unidade.getDescricao());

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

    public List<UnidadeMedida> buscarTudo() {
        List<UnidadeMedida> unidades = new ArrayList<>();
        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareStatement(SELECT_ALL);
            rs = ps.executeQuery();
            while (rs.next()) {
                UnidadeMedida unidade = new UnidadeMedida();
                dados(unidade, rs);
                unidades.add(unidade);
            }
        } catch (SQLException e) {
            String infor = e.getLocalizedMessage();
            LOG.log(Level.SEVERE, e, () -> "Erro ao buscar dados:" + infor);
        }
        return unidades;
    }
    
    public List<UnidadeMedida> buscarPorId(Integer valor) {
        List<UnidadeMedida> unidades = new ArrayList<>();
        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareStatement(SELECT_BY_ID);
            ps.setInt(1, valor);
            rs = ps.executeQuery();
            while(rs.next()){
                UnidadeMedida unidade = new UnidadeMedida();
                dados(unidade, rs);
                unidades.add(unidade);
            }
        } catch (SQLException e) {
            String infor = e.getLocalizedMessage();
            LOG.log(Level.SEVERE, e, () -> "Erro ao carregar dados" + infor);
        }
        return unidades;
    }

}
