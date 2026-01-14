
package inventory.converter;

import inventory.modelo.Item;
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

@FacesConverter("itemConverter")
public class ItemConverter implements Converter{

    public static Map<String, Item> mapa = new HashMap<>();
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
        if(value instanceof Item){
            Item item = (Item) value;
            mapa.put(String.valueOf(item.getId()), item);
            return String.valueOf(item.getId());
        }else{
            return null;
        }
    }
    
}

