package es.uniovi.eii.ds.fylesystem;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;

import es.uniovi.eii.ds.formaters.Formater;

public class FileSystem {

    /**
     * Copia un recurso (classpath) a un único Output, aplicando el formater
     * carácter a carácter. Devuelve estadísticas (rawRead, written).
     */
    public CopyResult copyFile(String filename, Output output, Formater formater) {
        long raw = 0;
        long written = 0;
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(filename)) {
            if (in == null) {
                System.out.println("Resource not found: " + filename);
                return new CopyResult(0, 0);
            }
            try (Reader reader = new InputStreamReader(in)) {
                output.open();
                int c;
                while ((c = reader.read()) != -1) {
                    raw++;
                    char ch = (char) c;
                    // aplicar formater si no es null
                    if (formater != null) {
                        ch = formater.formatCharacter(ch);
                    }
                    if (ch != '\0') {
                        output.write(ch);
                        written++;
                    }
                }
                output.close();
            }
        } catch (IOException e) {
            System.out.println("An error occurred while copying the file: " + e.getMessage());
        }
        return new CopyResult(raw, written);
    }

    /**
     * Copia a varios outputs. Si formatOnce == true, aplica formater una sola vez
     * y guarda el resultado intermedio (StringBuilder), luego lo escribe en cada Output
     * sin volver a formatear (evita re-cifrar).
     */
    public CopyResult copyToMultipleOutputs(String filename, List<Output> outputs, Formater formater, boolean formatOnce) {
        long raw = 0;
        long writtenTotal = 0;

        if (formatOnce) {
            // Primera pasada: leer y formatear a buffer
            StringBuilder buffer = new StringBuilder();
            try (InputStream in = getClass().getClassLoader().getResourceAsStream(filename)) {
                if (in == null) {
                    System.out.println("Resource not found: " + filename);
                    return new CopyResult(0, 0);
                }
                try (Reader reader = new InputStreamReader(in)) {
                    int c;
                    while ((c = reader.read()) != -1) {
                        raw++;
                        char ch = (char) c;
                        if (formater != null) ch = formater.formatCharacter(ch);
                        if (ch != '\0') buffer.append(ch);
                    }
                }
            } catch (IOException e) {
                System.out.println("Error during format-once pass: " + e.getMessage());
                return new CopyResult(raw, 0);
            }

            // Escribir buffer en cada output (sin volver a formatear)
            for (Output output : outputs) {
                try {
                    output.open();
                    for (int i = 0; i < buffer.length(); i++) {
                        output.write(buffer.charAt(i));
                        writtenTotal++;
                    }
                    output.close();
                } catch (IOException e) {
                    System.out.println("Error writing to output: " + e.getMessage());
                }
            }
            return new CopyResult(raw, buffer.length()); // written por destino es buffer.length()
        } else {
            // No formatOnce: copiar separadamente a cada output (aplica formater para cada output)
            long maxWritten = 0;
            for (Output output : outputs) {
                CopyResult r = copyFile(filename, output, formater);
                // raw será igual en cada uno (la primera pasada). Guardamos raw de la primera.
                if (raw == 0) raw = r.rawCharsRead;
                maxWritten += r.charsWritten;
            }
            return new CopyResult(raw, maxWritten); // suma escrita en todos los destinos
        }
    }
}
