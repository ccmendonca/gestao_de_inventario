
package inventory.modelo;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

/**
 * @cláudiomendonça
 */
public class Item implements Serializable {
    @Serial
    public static final long SerialVersionUID = 1L;
    
    private Integer id;
    private String descricao;
    private Integer quantidade;
    private Double preco;
    private String anoServico;
    private UnidadeMedida unidadeMedida;
    private EstadoConservacao estadoconservacao;
    private Sector sector;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public String getAnoServico() {
        return anoServico;
    }

    public void setAnoServico(String anoServico) {
        this.anoServico = anoServico;
    }

    public UnidadeMedida getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(UnidadeMedida unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public EstadoConservacao getEstadoconservacao() {
        return estadoconservacao;
    }

    public void setEstadoconservacao(EstadoConservacao estadoconservacao) {
        this.estadoconservacao = estadoconservacao;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 67 * hash + Objects.hashCode(this.id);
        hash = 67 * hash + Objects.hashCode(this.descricao);
        hash = 67 * hash + Objects.hashCode(this.quantidade);
        hash = 67 * hash + Objects.hashCode(this.preco);
        hash = 67 * hash + Objects.hashCode(this.anoServico);
        hash = 67 * hash + Objects.hashCode(this.unidadeMedida);
        hash = 67 * hash + Objects.hashCode(this.estadoconservacao);
        hash = 67 * hash + Objects.hashCode(this.sector);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Item other = (Item) obj;
        if (!Objects.equals(this.descricao, other.descricao)) {
            return false;
        }
        if (!Objects.equals(this.anoServico, other.anoServico)) {
            return false;
        }
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        if (!Objects.equals(this.quantidade, other.quantidade)) {
            return false;
        }
        if (!Objects.equals(this.preco, other.preco)) {
            return false;
        }
        if (!Objects.equals(this.unidadeMedida, other.unidadeMedida)) {
            return false;
        }
        if (!Objects.equals(this.estadoconservacao, other.estadoconservacao)) {
            return false;
        }
        return Objects.equals(this.sector, other.sector);
    }

    @Override
    public String toString() {
        return "Item{" + "id=" + id + ", descricao=" + descricao + ", quantidade=" + quantidade + ", preco=" + preco + ", anoServico=" + anoServico + ", unidadeMedida=" + unidadeMedida + ", estadoconservacao=" + estadoconservacao + ", sector=" + sector + '}';
    }
    
    
    
    
}
