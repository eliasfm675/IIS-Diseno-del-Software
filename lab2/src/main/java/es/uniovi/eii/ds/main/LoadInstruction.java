package es.uniovi.eii.ds.main;

public class LoadInstruction implements Instruction {

	@Override
	public void compute(VirtualMachine vm) {
		int address = vm.getStack().pop();
		vm.getStack().push(vm.getMemory()[address]);
		vm.setIp(vm.getIp()+1);

	}

}
