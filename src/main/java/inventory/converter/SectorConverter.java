
package inventory.converter;

import inventory.modelo.Sector;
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

@FacesConverter("sectorConverter")
public class SectorConverter implements Converter{

    public static Map<String, Sector> mapa = new HashMap<>();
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
        if(value instanceof Sector){
            Sector sector = (Sector) value;
            mapa.put(String.valueOf(sector.getId()), sector);
            return String.valueOf(sector.getId());
        }else{
            return null;
        }
    }
    
}
