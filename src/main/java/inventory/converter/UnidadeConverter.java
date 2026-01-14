
package inventory.converter;

import inventory.modelo.UnidadeMedida;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;
import jakarta.faces.convert.FacesConverter;
import java.util.HashMap;
import java.util.Map;

/**
 * @cláudiomendonça
 */

@FacesConverter("unidadeConverter")
public class UnidadeConverter implements Converter{

    public static Map<String, UnidadeMedida> mapa = new HashMap<>();
    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {
        try {
            return mapa.get(value);
        } catch (NumberFormatException e) {
            throw new ConverterException(new FacesMessage("Id inválido"), e);
        }
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if(value instanceof UnidadeMedida){
            UnidadeMedida unidadeMedida = (UnidadeMedida) value;
            mapa.put(String.valueOf(unidadeMedida.getId()), unidadeMedida);
            return String.valueOf(unidadeMedida.getId());
        }else{
            return null;
        }
    }
    
}
