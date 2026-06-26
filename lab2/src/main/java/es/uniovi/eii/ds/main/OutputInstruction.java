package es.uniovi.eii.ds.main;

public class OutputInstruction implements Instruction {

	@Override
	public void compute(VirtualMachine vm) {
		System.out.println(vm.getStack().pop());
		vm.setIp(vm.getIp()+1);

	}

}
