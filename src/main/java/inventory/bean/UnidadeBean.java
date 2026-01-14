
package inventory.bean;

import inventory.dao.UnidadeDao;
import inventory.modelo.UnidadeMedida;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Named;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @claudiomendonca
 */

@Named(value = "unidadeBean")
@ViewScoped
public class UnidadeBean implements Serializable {
    
    @Inject
    private transient UnidadeDao unidadeDAO;
    private List<UnidadeMedida> unidades = new ArrayList<>();
    private UnidadeMedida unidade = new UnidadeMedida();
    
    private UnidadeMedida selecionada;
    private UnidadeMedida sector = new UnidadeMedida();
    
    @PostConstruct
    public void init(){
        unidades = unidadeDAO.buscarTudo();
        unidade = new UnidadeMedida();
        
    }
  
    public String guardar(){
        unidadeDAO.guardar(unidade);
        //messages.info("Unidade registada com sucesso!");
        sector = new UnidadeMedida();
        return "";
    }
    
    public String editar(){
        unidadeDAO.atualizar(unidade);
        sector = new UnidadeMedida();
        return "";
    }
    public String selecionar(UnidadeMedida unidade){
        //UnidadeMedida = unidade;
        return "";
        
    }

    public UnidadeDao getUnidadeDAO() {
        return unidadeDAO;
    }

    public void setUnidadeDAO(UnidadeDao unidadeDAO) {
        this.unidadeDAO = unidadeDAO;
    }

    public List<UnidadeMedida> getUnidades() {
        return unidades;
    }

    public void setUnidades(List<UnidadeMedida> unidades) {
        this.unidades = unidades;
    }

    public UnidadeMedida getUnidade() {
        return unidade;
    }

    public void setUnidade(UnidadeMedida unidade) {
        this.unidade = unidade;
    }
    
    
    
}
