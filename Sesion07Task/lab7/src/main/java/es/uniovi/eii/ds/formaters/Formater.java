package es.uniovi.eii.ds.formaters;

public interface Formater {
    /**
     * Aplica la transformación a un carácter.
     * Si el carácter debe eliminarse (p.ej. \r en CRLF), devuelve '\0'.
     */
    char formatCharacter(char c);
}
