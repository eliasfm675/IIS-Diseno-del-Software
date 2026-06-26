package slides.layout;

import java.util.*;

import slides.content.Placeholder;
import slides.model.adapter.Layout;

public abstract class LayoutAbstract implements Layout
{
    // asocia los marcadores de posición de esta disposición con la posición
    // que ocupan en el mismo (simulada aquí mediante una simple cadena de texto
    // como "CENTER", "TOP", "BOTTOM_LEFT" o similares; en un caso real sería
    // un objeto con toda la información necesaria para cada tipo de layout)
    protected Map<Placeholder, String> positions = new LinkedHashMap<>();
    // los marcadores de posición (títulos, listas, imágenes...) de este layout
    protected List<Placeholder> placeholders = new ArrayList<>();


    @Override
    public void addPlaceholder(String position, Placeholder placeholder) 
    {
        placeholders.add(placeholder);
        positions.put(placeholder, position);
    }
    @Override
    public List<Placeholder> getPlaceholders()
    {
        return Collections.unmodifiableList(placeholders);
    }
    @Override
    public String getPosition(Placeholder placeholder)
    {
        if (!positions.containsKey(placeholder))
            throw new IllegalArgumentException("Este layout no contiene ese marcador: " + placeholder);
        return positions.get(placeholder);
    }

    
    public abstract String toString();

}