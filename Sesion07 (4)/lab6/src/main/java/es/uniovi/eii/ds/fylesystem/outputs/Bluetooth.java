package es.uniovi.eii.ds.fylesystem.outputs;

import java.io.IOException;

import es.uniovi.eii.ds.fylesystem.Output;

public class Bluetooth implements Output {

    private final String device;
    private StringBuilder output;

    public Bluetooth(String device) {
        this.device = device;
    }

    @Override
    public void open() throws IOException {
        output = new StringBuilder();
        output.append("\n--- START Bluetooth [" + device + "]\n");
    }

    @Override
    public void write(char c) throws IOException {
        output.append(c);
    }

    @Override
    public void close() throws IOException {
        System.out.println(output.toString());
        System.out.println("--- END   Bluetooth");
    }
}
