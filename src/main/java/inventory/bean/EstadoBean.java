
package inventory.bean;

import inventory.dao.EstadoDao;
import inventory.modelo.EstadoConservacao;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import java.io.Serializable;
import java.util.List;

/**
 *@claudiomendonca
 */
@Named(value = "estadoBean")
@SessionScoped
public class EstadoBean implements Serializable {

   @Inject
    private transient EstadoDao estadoDao;
    private List<EstadoConservacao> estados;
    private List<EstadoConservacao> pesquisado;
    
    private EstadoConservacao selecionado;
    private EstadoConservacao estado = new EstadoConservacao();
    
    
    
    @PostConstruct
    public void inicializar() throws Exception{
        estados = estadoDao.buscarTudo();
        estado = new EstadoConservacao();
    }

    public String guardar(){
        estadoDao.guardar(estado);
        //messages.info("Estado registado com sucesso!");
        estado = new EstadoConservacao();
        return "";
    }
    
    public String editar(){
        estadoDao.atualizar(estado);
        estado = new EstadoConservacao();
        return "";
    }
    public String selecionar(EstadoConservacao estado){
        //EstadoConservacao = estado;
        return "";
        
    }

    public EstadoDao getEstadoDao() {
        return estadoDao;
    }

    public void setEstadoDao(EstadoDao estadoDao) {
        this.estadoDao = estadoDao;
    }

    public List<EstadoConservacao> getEstados() {
        return estados;
    }

    public void setEstados(List<EstadoConservacao> estados) {
        this.estados = estados;
    }

    public List<EstadoConservacao> getPesquisado() {
        return pesquisado;
    }

    public void setPesquisado(List<EstadoConservacao> pesquisado) {
        this.pesquisado = pesquisado;
    }

    public EstadoConservacao getSelecionado() {
        return selecionado;
    }

    public void setSelecionado(EstadoConservacao selecionado) {
        this.selecionado = selecionado;
    }

    public EstadoConservacao getEstado() {
        return estado;
    }

    public void setEstado(EstadoConservacao estado) {
        this.estado = estado;
    }

}
