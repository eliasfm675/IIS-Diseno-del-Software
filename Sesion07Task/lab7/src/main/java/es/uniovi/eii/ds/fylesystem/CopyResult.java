package es.uniovi.eii.ds.fylesystem;

public class CopyResult {
    public final long rawCharsRead;      // caracteres leídos del origen (antes de formatear)
    public final long charsWritten;     // caracteres escritos al destino (después de formatear)
    public CopyResult(long rawCharsRead, long charsWritten) {
        this.rawCharsRead = rawCharsRead;
        this.charsWritten = charsWritten;
    }
}
