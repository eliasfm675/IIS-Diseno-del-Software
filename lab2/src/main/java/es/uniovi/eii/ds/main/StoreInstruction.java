package es.uniovi.eii.ds.main;

public class StoreInstruction implements Instruction {

	@Override
	public void compute(VirtualMachine vm) {
		int value = vm.getStack().pop(); int address = vm.getStack().pop();
		vm.setMemory(address, value);
		vm.setIp(vm.getIp()+1);

	}

}
