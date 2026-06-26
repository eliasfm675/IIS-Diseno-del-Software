package es.uniovi.eii.ds.main;

public class PushInstruction implements Instruction {
	private int argument;
	public PushInstruction(int argument) {
		this.argument = argument;
	}
	@Override
	public void compute(VirtualMachine vm) {
		vm.getStack().push(argument);
		vm.setIp(vm.getIp()+1);

	}

}
