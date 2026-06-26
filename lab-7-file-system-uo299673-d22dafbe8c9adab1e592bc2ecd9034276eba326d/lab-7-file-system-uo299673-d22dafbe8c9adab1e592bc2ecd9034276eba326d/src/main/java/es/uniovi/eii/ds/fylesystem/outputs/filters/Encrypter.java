package es.uniovi.eii.ds.fylesystem.outputs.filters;

import java.io.IOException;

import es.uniovi.eii.ds.fylesystem.Output;

public class Encrypter extends Filter {
    public Encrypter(Output output) {
        super(output);
    }

    @Override
    public void write(char c) throws IOException {
        output.write(Character.isLetterOrDigit(c) ? (char) (c + 1) : c);
    }

}
