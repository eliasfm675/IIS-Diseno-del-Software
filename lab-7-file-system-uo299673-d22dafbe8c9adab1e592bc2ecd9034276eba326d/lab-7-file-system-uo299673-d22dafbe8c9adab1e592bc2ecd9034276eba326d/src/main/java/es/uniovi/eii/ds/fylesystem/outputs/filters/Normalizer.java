package es.uniovi.eii.ds.fylesystem.outputs.filters;

import java.io.IOException;

import es.uniovi.eii.ds.fylesystem.Output;

public class Normalizer extends Filter {

	   private char lastChar;

	    public Normalizer(Output output) {
	        super(output);
	    }

	    @Override
	    public void write(char c) throws IOException {
	        if (lastChar == '\r') {
	            if (c != '\n')
	                output.write('\r');
	        }
	        output.write(c);
	        lastChar = c;
	    }

}
