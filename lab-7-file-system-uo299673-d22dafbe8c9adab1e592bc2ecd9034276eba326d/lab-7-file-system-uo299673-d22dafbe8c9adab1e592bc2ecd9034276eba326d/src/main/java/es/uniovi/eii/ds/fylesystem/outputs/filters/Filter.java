package es.uniovi.eii.ds.fylesystem.outputs.filters;

import java.io.IOException;

import es.uniovi.eii.ds.fylesystem.Output;

public abstract class Filter implements Output {
	protected Output output;
	public Filter(Output output){
		this.output = output;
	}
	@Override
	public void open() throws IOException {
		output.open();

	}

	@Override
	public abstract void write(char c) throws IOException;

	@Override
	public void close() throws IOException {
		output.close();

	}

}
