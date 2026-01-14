
package inventory.bean;

import inventory.dao.SectorDao;
import inventory.modelo.Sector;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import java.io.Serializable;
import java.util.List;

/**
 * @claudiomendonca
 */
@Named(value = "sectorBean")
@SessionScoped
public class SectorBean implements Serializable {

   @Inject
    private transient SectorDao sectorDao;
    private List<Sector> sectores;
    private List<Sector> pesquisado;
    
    private Sector selecionado;
    private Sector sector = new Sector();
    
    
    @PostConstruct
    public void inicializar() throws Exception{
        sectores = sectorDao.buscarTudo();
        sector = new Sector();
    }

    public String guardar(){
        sectorDao.guardar(sector);
        //messages.info("Sector registado com sucesso!");
        sector = new Sector();
        return "";
    }
    
    public String editar(){
        sectorDao.atualizar(sector);
        sector = new Sector();
        return "";
    }
    public String selecionar(Sector sector){
        //Sector = sector;
        return "";
        
    }

    public SectorDao getSectorDao() {
        return sectorDao;
    }

    public void setSectorDao(SectorDao sectorDao) {
        this.sectorDao = sectorDao;
    }

    public List<Sector> getSectores() {
        return sectores;
    }

    public void setSectores(List<Sector> sectores) {
        this.sectores = sectores;
    }

    public List<Sector> getPesquisado() {
        return pesquisado;
    }

    public void setPesquisado(List<Sector> pesquisado) {
        this.pesquisado = pesquisado;
    }

    public Sector getSelecionado() {
        return selecionado;
    }

    public void setSelecionado(Sector selecionado) {
        this.selecionado = selecionado;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }
    
    
}
