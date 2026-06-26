package es.uniovi.eii.ds.formaters;

public class NormalizingFormater implements Formater {
    // Convierte CRLF (\r\n) en '\n' devolviendo '\0' para el '\r'.
    private char prev = '\0';

    @Override
    public char formatCharacter(char c) {
        if (c == '\r') {
            prev = '\r';
            return '\0'; // eliminar el \r
        }
        if (c == '\n' && prev == '\r') {
            prev = '\0';
            return '\n'; // entregamos solo '\n'
        }
        prev = c;
        return c;
    }
}
