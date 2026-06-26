package es.uniovi.eii.ds.main;

import java.io.*;
import java.util.*;

public class Main {

	private static List<Instruction> instructions = new ArrayList<>();

	private static Scanner console = new Scanner(System.in);
	private static final String FILENAME = "factorial.txt";

	public static void main(String[] args) throws Exception {

		VirtualMachine vm = new VirtualMachine(InstructionParser.load(FILENAME));

		vm.executeProgram();
	}

}
