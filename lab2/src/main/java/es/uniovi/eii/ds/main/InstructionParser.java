package es.uniovi.eii.ds.main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class InstructionParser {

	public static List<Instruction> load(String filename) throws IOException{
			BufferedReader bf = new BufferedReader(new FileReader(filename));
			List<Instruction> insList = new ArrayList<>();
			String line;
			while((line = bf.readLine())!=null) {
				if(line.trim().isEmpty()) {
					continue;
				}
				insList.add(parse(line));
			}
			bf.close();
			return insList;
		
	}
	public static Instruction parse(String line) {
		String[] tokens = line.trim().split(" ");
		 switch (tokens[0]) {
         case "push": return new PushInstruction(Integer.parseInt(tokens[1]));
         case "add": return new AddInstruction();
         case "sub": return new SubInstruction();
         case "mul": return new MulInstruction();
         case "jmp": return new JmpInstruction(Integer.parseInt(tokens[1]));
         case "jmpg": return new JmpgInstruction(Integer.parseInt(tokens[1]));
         case "load": return new LoadInstruction();
         case "store": return new StoreInstruction();
         case "input": return new InputInstruction();
         case "output": return new OutputInstruction();
         default: throw new IllegalArgumentException("Unknown instruction was introduced --> " + tokens[0]);
 	}
}
}