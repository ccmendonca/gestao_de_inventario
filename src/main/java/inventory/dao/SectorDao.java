
package inventory.dao;

import inventory.connection.DBConnection;
import inventory.modelo.Sector;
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
public class SectorDao {
    
    private Logger LOG = Logger.getLogger(MethodHandles.lookup().lookupClass().getName());
    private String INSERT = "insert into sector (codigo, abreviatura, nome) values (?,?)";
    private String UPDATE = "update sector set codigo = ?, abreviatura = ?, nome = ? where codigo = ?";
    private String DELETE = "delete from sector where codigo  = ?";
    private String SELECT_ALL = "select * from sector";
    private String SELECT_BY_ID = "select * from sector where codigo = ?";
    private String SELECT_BY_NAME = "select * from sector where abreviatura = ? Or nome = ?";
    
    Connection conn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    Boolean verifique = false;
    
    public void dados(Sector sect, ResultSet rs){
        try {
              sect.setId(rs.getInt("codigo"));
        sect.setAbreviatura(rs.getString("abreviatura"));
        sect.setDescricao(rs.getString("nome"));
        } catch (SQLException e) {
        }
    }
    
    public boolean guardar(Sector sector){
        
        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareStatement(INSERT);
            ps.setInt(1, sector.getId());
            ps.setString(2, sector.getAbreviatura());
            ps.setString(3, sector.getDescricao());
            
            int execute = ps.executeUpdate();
            if(execute > 0){
                System.out.println("Dados inseridos com sucesso!" + ps.getUpdateCount());
            }
            return verifique;
        } catch (SQLException e) {
            String infor = e.getLocalizedMessage();
            LOG.log(Level.SEVERE, e, () -> "Erro de inserção de dados {0} " + infor);
            return false;
        }
    }
    
        public boolean atualizar(Sector sector) {

        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareStatement(UPDATE);
            ps.setInt(1, sector.getId());
            ps.setString(2, sector.getAbreviatura());
            ps.setString(3, sector.getDescricao());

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
        
        public List<Sector> buscarTudo(){
        List<Sector> sectores = new ArrayList<>();
        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareCall(SELECT_ALL);
            rs = ps.executeQuery();
            while(rs.next()){
                Sector sector = new Sector();
                dados(sector, rs);
                sectores.add(sector);
           }
        } catch (SQLException e) {
            String infor = e.getLocalizedMessage();
            LOG.log(Level.SEVERE, e, () -> "Erro ao carregar dados" + infor);
        }
        return sectores;
    }
    
    public List<Sector> buscarPorId(Integer valor) {
        List<Sector> sectores = new ArrayList<>();
        try {
            conn = DBConnection.getConexao();
            ps = conn.prepareStatement(SELECT_BY_ID);
            ps.setInt(1, valor);
            rs = ps.executeQuery();
            while(rs.next()){
                Sector sector = new Sector();
                dados(sector, rs);
                sectores.add(sector);
            }
        } catch (SQLException e) {
            String infor = e.getLocalizedMessage();
            LOG.log(Level.SEVERE, e, () -> "Erro ao carregar dados" + infor);
        }
        return sectores;
    }
}
