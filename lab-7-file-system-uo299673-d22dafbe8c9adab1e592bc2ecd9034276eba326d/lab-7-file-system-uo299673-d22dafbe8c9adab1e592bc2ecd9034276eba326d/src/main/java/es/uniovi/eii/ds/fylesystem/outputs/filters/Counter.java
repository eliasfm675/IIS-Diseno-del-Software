package es.uniovi.eii.ds.fylesystem.outputs.filters;

import java.io.IOException;

import es.uniovi.eii.ds.fylesystem.Output;

public class Counter extends Filter {

    private int count;

    public Counter(Output output) {
        super(output);
    }

    @Override
    public void write(char c) throws IOException {
        count++;
        output.write(c);
    }

    public int value() {
        return count;
    }
}
