package es.uniovi.eii.ds.main;

import java.util.Scanner;

public class InputInstruction implements Instruction {

	@SuppressWarnings("resource")
	@Override
	public void compute(VirtualMachine vm) {
		System.out.print("Enter a number: ");
		vm.getStack().push(new Scanner(System.in).nextInt());
		vm.setIp(vm.getIp()+1);

	}

}
