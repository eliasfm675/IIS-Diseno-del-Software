package es.uniovi.eii.ds.fylesystem.outputs.filters;

import java.io.IOException;

import es.uniovi.eii.ds.fylesystem.Output;

public class Spaces extends Filter{
	  private char lastChar;

	    public Spaces(Output output) {
	        super(output);
	    }

	    @Override
	    public void write(char c) throws IOException {
	        if (c == ' ' && lastChar == ' ')
	            return;
	        lastChar = c;
	        output.write(c);
	    }

}
