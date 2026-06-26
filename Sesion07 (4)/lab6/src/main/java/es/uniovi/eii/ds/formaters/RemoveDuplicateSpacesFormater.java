package es.uniovi.eii.ds.formaters;

public class RemoveDuplicateSpacesFormater implements Formater {
    private boolean lastWasSpace = false;

    @Override
    public char formatCharacter(char c) {
        if (c == ' ') {
            if (lastWasSpace) {
                return '\0';
            } else {
                lastWasSpace = true;
                return c;
            }
        } else {
            lastWasSpace = false;
            return c;
        }
    }
}
