
package inventory.dao;

import inventory.connection.DBConnection;
import inventory.modelo.EstadoConservacao;
import inventory.modelo.Item;
import inventory.modelo.Sector;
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
public class ItemDao {
    
    private Logger LOG = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());
    private String INSERT = "insert into item (codigo, descricao_item, quantidade, preco, anoservico, codigounidade, codigoestado, codigosector) values(?,?,?,?,?,?,?,?)";
    private String UPDATE = "update item set codigo = ?, descricao_item = ?, quantidade = ?, preco = ?, anoservico = ?, codigounidade = ?, codigoestado = ?, codigosector = ? where codigo = ?";
    private String DELETE = "delete from item where codigo = ?";
    private String SELECT_ALL = "select * from item";
    private String SELECT_BY_ID = "select * from item where codigo = ?";
    private String SELECT_ALEATORY = "select * from item where codigo = ?"
            + "                     Or descicao_item = ?"
            + "                     Or anoservico = ?"
            + "                     Or codigosector = ?";
    
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    Boolean verifique = false;
    
    public void dados(Item item, ResultSet rs) throws Exception{
        item.setId(rs.getInt("codigo"));
        item.setDescricao(rs.getString("descricao_item"));
        item.setQuantidade(rs.getInt("quantidade"));
        item.setPreco(rs.getDouble("preco"));
        item.setAnoServico(rs.getString("anoservico"));
        UnidadeMedida um = new UnidadeMedida();
        um.setId(rs.getInt("codigo"));
        um.setDescricao(rs.getString("descricao"));
        item.setUnidadeMedida(um);
        EstadoConservacao estado = new EstadoConservacao();
        estado.setId(rs.getInt("codigo"));
        estado.setDescricao(rs.getString("descricao_estado"));
        item.setEstadoconservacao(estado);
        Sector sect = new Sector();
        sect.setId(rs.getInt("codigo"));
        sect.setAbreviatura(rs.getString("abreviatura"));
        sect.setDescricao(rs.getString("nome"));
        item.setSector(sect);
        
}
    
    @Dependent
    public Boolean guardar(Item item) {

        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareStatement(INSERT);
            ps.setInt(1, item.getId());
            ps.setString(2, item.getDescricao());
            ps.setInt(3, item.getQuantidade());
            ps.setDouble(4, item.getPreco());
            ps.setString(5, item.getAnoServico());
            ps.setInt(6, item.getUnidadeMedida().getId());
            ps.setInt(7, item.getEstadoconservacao().getId());
            ps.setInt(8, item.getSector().getId());
            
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

    public boolean atualizar(Item item) {

        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareStatement(UPDATE);
            ps.setInt(1, item.getId());
            ps.setString(2, item.getDescricao());
            ps.setInt(3, item.getQuantidade());
            ps.setDouble(4, item.getPreco());
            ps.setString(5, item.getAnoServico());
            ps.setInt(6, item.getUnidadeMedida().getId());
            ps.setInt(7, item.getEstadoconservacao().getId());
            ps.setInt(8, item.getSector().getId());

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

    public List<Item> buscarTudo() throws Exception {
        List<Item> itens = new ArrayList<>();
        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareStatement(SELECT_ALL);
            rs = ps.executeQuery();
            while (rs.next()) {
                Item item = new Item();
                dados(item, rs);
                itens.add(item);
            }
        } catch (SQLException e) {
            String infor = e.getLocalizedMessage();
            LOG.log(Level.SEVERE, e, () -> "Erro ao buscar dados:" + infor);
        }
        return itens;
    }
    
    public List<Item> buscarPorId(Integer valor) throws Exception {
        List<Item> itens = new ArrayList<>();
        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareStatement(SELECT_BY_ID);
            ps.setInt(1, valor);
            rs = ps.executeQuery();
            while(rs.next()){
                Item item = new Item();
                dados(item, rs);
                itens.add(item);
            }
        } catch (SQLException e) {
            String infor = e.getLocalizedMessage();
            LOG.log(Level.SEVERE, e, () -> "Erro ao carregar dados" + infor);
        }
        return itens;
    }
    
    public List<Item> aleatorio(Object especifily) throws Exception {
        List<Item> itens = new ArrayList<>();
        try {
            conn = DBConnection.getConexao();
            String padron = "%" + especifily + "%";
            ps = conn.prepareStatement(SELECT_ALEATORY);
            ps.setObject(1, padron);
            ps.setObject(2, padron);
            ps.setObject(3, padron);
            ps.setObject(4, padron);
            rs = ps.executeQuery();
            while (rs.next()) {
                Item item = new Item();
                dados(item, rs);
                itens.add(item);
            }

        } catch (SQLException ex) {
            String infor = ex.getLocalizedMessage();
            LOG.log(Level.SEVERE, ex, () -> "Erro ao carregar dados" + infor);
        }
        return itens;
    }

    
}
