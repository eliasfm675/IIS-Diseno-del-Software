package es.uniovi.eii.ds.main;

import java.util.Arrays;

import es.uniovi.eii.ds.formaters.CompositeFormater;
import es.uniovi.eii.ds.formaters.EncryptingFormater;
import es.uniovi.eii.ds.formaters.Formater;
import es.uniovi.eii.ds.formaters.NormalizingFormater;
import es.uniovi.eii.ds.formaters.RemoveDuplicateSpacesFormater;
import es.uniovi.eii.ds.fylesystem.CopyResult;
import es.uniovi.eii.ds.fylesystem.FileSystem;
import es.uniovi.eii.ds.fylesystem.Output;
import es.uniovi.eii.ds.fylesystem.outputs.Bluetooth;
import es.uniovi.eii.ds.fylesystem.outputs.FileOutput;
import es.uniovi.eii.ds.fylesystem.outputs.Internet;

public class Main {

    public static void main(String[] args) {

        FileSystem system = new FileSystem();

        // FORMATERS básicos
        Formater encrypt = new EncryptingFormater();
        Formater normalize = new NormalizingFormater();
        Formater removeSpaces = new RemoveDuplicateSpacesFormater();
        Formater normalizeAndRemoveSpaces = new CompositeFormater(normalize, removeSpaces);
        Formater normalizeThenEncrypt = new CompositeFormater(normalize, encrypt);

        // ---------- Uso básico: copia a disco sin formatear (Initial redesign) ----------
        System.out.println("\n\n\n---------- Initial redesignt ----------");
        system.copyFile("private.txt", new FileOutput("a.txt"), null); // sin cifrar

        // ---------- Enviar cifrado por Internet y Bluetooth (Initial redesign) ----------
        system.copyFile("private.txt", new Internet("156.35.233.143"), encrypt);
        system.copyFile("private.txt", new Bluetooth("César's iPhone"), encrypt);

        // ---------- Modification 1: opción de cifrar al copiar a disco ----------
        System.out.println("\n\n\n---------- Modification 1 ----------");
        system.copyFile("private.txt", new FileOutput("a_unciphered.txt"), null); // sin cifrar
        system.copyFile("private.txt", new FileOutput("b_ciphered.txt"), encrypt);  // cifrado

        // ---------- Modification 2: Internet con opciones combinables ----------
        System.out.println("\n\n\n---------- Modification 2 ----------");
        // Normalizado
        system.copyFile("private.txt", new Internet("1.1.1.1"), normalize);
        // Sin espacios repetidos
        system.copyFile("private.txt", new Internet("1.1.1.2"), removeSpaces);
        // Normalizado y sin espacios repetidos
        system.copyFile("private.txt", new Internet("1.1.1.3"), normalizeAndRemoveSpaces);

        // ---------- Modification 3: contar caracteres copiados ----------
        System.out.println("\n\n\n---------- Modification 3 ----------");
        CopyResult r3 = system.copyFile("private.txt", new Internet("1.1.1.1"), null);
        System.out.println(r3.charsWritten + " characters copied");

        // ---------- Modification 4: antes y después al normalizar/eliminar espacios ----------
        System.out.println("\n\n\n---------- Modification 4 ----------");
        // Para saber 'antes' y 'después' necesitamos leer sin formatear (raw) y con formateo.
        // Ya lo devolvemos en CopyResult: rawCharsRead = antes, charsWritten = después.
        CopyResult r4 = system.copyFile("private.txt", new Internet("1.1.1.1"), normalize);
        System.out.println("Before normalisation there were " + r4.rawCharsRead + " characters");
        System.out.println("After normalisation, " + r4.charsWritten + " characters were copied");

        // ---------- Modification 5: cifrar una sola vez y enviar a Internet y Bluetooth ----------
        System.out.println("\n\n\n---------- Modification 5 ----------");
        Output internet = new Internet("1.1.1.1");
        Output bluetooth = new Bluetooth("César's iPhone");
        // formatOnce = true -> aplicamos 'encrypt' solo una vez y reusamos el resultado en ambos output
        CopyResult r5 = system.copyToMultipleOutputs("private.txt", Arrays.asList(internet, bluetooth), encrypt, true);

        // Opcional: imprimir resumen
        System.out.println("Raw characters read: " + r5.rawCharsRead + ", characters after formatting: " + r5.charsWritten);
    }
}
