package es.uniovi.eii.ds.fylesystem.outputs.filters;

import java.io.IOException;

import es.uniovi.eii.ds.fylesystem.Output;

public class Fork implements Output{
	private Output output1;
	private Output output2;
	public Fork(Output output1, Output output2) {
		this.output1 = output1;
		this.output2 = output2;
	}

	@Override
	public void write(char c) throws IOException {
		output1.write(c);
		output2.write(c);

	}

	@Override
	public void open() throws IOException {
		output1.open();
		output2.open();
		
	}

	@Override
	public void close() throws IOException {
		output1.close();
		output2.close();
		
	}

}
