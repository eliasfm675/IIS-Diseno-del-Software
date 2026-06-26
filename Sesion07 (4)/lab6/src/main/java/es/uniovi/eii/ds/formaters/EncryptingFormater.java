package es.uniovi.eii.ds.formaters;

public class EncryptingFormater implements Formater {

    @Override
    public char formatCharacter(char c) {
        if (Character.isLetter(c) || Character.isDigit(c)) {
            return (char) (c + 1);
        }
        return c;
    }
}
