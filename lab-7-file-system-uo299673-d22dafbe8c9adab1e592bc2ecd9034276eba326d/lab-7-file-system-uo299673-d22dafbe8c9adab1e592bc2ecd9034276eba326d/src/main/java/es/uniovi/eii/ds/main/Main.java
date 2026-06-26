package es.uniovi.eii.ds.main;

import es.uniovi.eii.ds.fylesystem.FileSystem;
import es.uniovi.eii.ds.fylesystem.outputs.Bluetooth;
import es.uniovi.eii.ds.fylesystem.outputs.FileOutput;
import es.uniovi.eii.ds.fylesystem.outputs.Internet;
import es.uniovi.eii.ds.fylesystem.outputs.filters.Counter;
import es.uniovi.eii.ds.fylesystem.outputs.filters.Encrypter;
import es.uniovi.eii.ds.fylesystem.outputs.filters.Fork;
import es.uniovi.eii.ds.fylesystem.outputs.filters.Normalizer;
import es.uniovi.eii.ds.fylesystem.outputs.filters.Spaces;

public class Main {
	
	public static void main(String[] args) {
		
		FileSystem system = new FileSystem();

		system.copyFile("private.txt", new FileOutput("copy.txt"));
		system.copyFile("private.txt", new Internet("156.35.233.143"));
		system.copyFile("private.txt", new Bluetooth("César's iPhone"));

		//-- Initial redesign --------------------------------
				// Added filters: Normalize, Encrypt and CollapseSpaces

				print("Initial redesign");
				system.copyFile("private.txt", new Normalizer(new FileOutput("copy.txt")));
				system.copyFile("private.txt", new Encrypter(new Internet("156.35.233.143")));
				system.copyFile("private.txt", new Encrypter(new Spaces(new Bluetooth("César's iPhone"))));

				//-- Modification 1 ----------------------------------
				// No changes

				print("Modification 1");
				system.copyFile("private.txt", new Normalizer(new FileOutput("a.txt")));
				system.copyFile("private.txt", new Normalizer(new Encrypter(new FileOutput("b.txt"))));

				//-- Modification 2 ----------------------------------
				// No changes

				print("Modification 2");
				system.copyFile("private.txt", new Normalizer(new Internet("1.1.1.1")));
				system.copyFile("private.txt", new Spaces(new Internet("1.1.1.2")));
				system.copyFile("private.txt", new Normalizer(new Spaces(new Internet("1.1.1.3"))));

				//-- Modification 3 ----------------------------------
				// Added Counter filter

				print("Modification 3");
				Counter counter = new Counter(new Internet("1.1.1.1"));
				system.copyFile("private.txt", counter);
				System.out.println(counter.value() + " characters copied");

				//-- Modification 4 ----------------------------------
				// No changes

				print("Modification 4");
				Counter after = new Counter(new Internet("1.1.1.1"));
				Counter before = new Counter(new Normalizer(after));
				system.copyFile("private.txt", before);
				System.out.println("Before normalisation there were " + before.value() + " characters");
				System.out.println("After normalisation, " + after.value() + " characters were copied");

				// -- Modification 5 ----------------------------------
				// Added Fork filter

				print("Modification 5");
				system.copyFile("private.txt", new Fork(new Encrypter(new Internet("1.1.1.1")), new Encrypter(new Bluetooth("César's iPhone"))));
			}
	

	private static void print(String message) {
		System.out.println("\n\n\n---------- " + message + " ----------");
	}
}
