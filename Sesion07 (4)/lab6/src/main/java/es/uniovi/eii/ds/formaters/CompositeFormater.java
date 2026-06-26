package es.uniovi.eii.ds.formaters;

import java.util.Arrays;
import java.util.List;

public class CompositeFormater implements Formater {
    private final List<Formater> list;

    public CompositeFormater(Formater... formaters) {
        this.list = Arrays.asList(formaters);
    }

    @Override
    public char formatCharacter(char c) {
        char curr = c;
        for (Formater f : list) {
            curr = f.formatCharacter(curr);
            if (curr == '\0') return '\0';
        }
        return curr;
    }
}
