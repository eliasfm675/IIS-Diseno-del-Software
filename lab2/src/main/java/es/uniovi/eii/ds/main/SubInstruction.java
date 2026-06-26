package es.uniovi.eii.ds.main;

public class SubInstruction implements Instruction {

	@Override
	public void compute(VirtualMachine vm) {
		MyStack stack = vm.getStack();
		stack.push(stack.pop() - stack.pop());
		vm.setIp(vm.getIp()+1);
		

	}

}
