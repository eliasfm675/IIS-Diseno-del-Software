package es.uniovi.eii.ds.main;

public class JmpInstruction implements Instruction {
	private int argument;
	public JmpInstruction(int argument) {
		this.argument = argument;
	}
	@Override
	public void compute(VirtualMachine vm) {
		vm.setIp(argument);

	}

}
