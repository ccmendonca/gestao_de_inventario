
package inventory.modelo;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

/**
 * @cláudiomendonça
 */
public class Sector implements Serializable {
    
    @Serial
    public static final long serialVersionUID = 1L;
    
    private Integer id;
    private String abreviatura;
    private String descricao;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 83 * hash + Objects.hashCode(this.id);
        hash = 83 * hash + Objects.hashCode(this.abreviatura);
        hash = 83 * hash + Objects.hashCode(this.descricao);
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
        final Sector other = (Sector) obj;
        if (!Objects.equals(this.abreviatura, other.abreviatura)) {
            return false;
        }
        if (!Objects.equals(this.descricao, other.descricao)) {
            return false;
        }
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "sector{" + "id=" + id + ", abreviatura=" + abreviatura + ", descricao=" + descricao + '}';
    }
    
    
    
}
