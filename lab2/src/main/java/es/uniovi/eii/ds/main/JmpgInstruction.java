package es.uniovi.eii.ds.main;

public class JmpgInstruction implements Instruction {
	private int argument;
	public JmpgInstruction(int argument){
		this.argument = argument;
	}
	@Override
	public void compute(VirtualMachine vm) {
		int a = vm.getStack().pop(); int b = vm.getStack().pop();
		if(a>b) {
			vm.setIp(argument);
		}else {
			vm.setIp(vm.getIp()+1);
		}

	}

}
