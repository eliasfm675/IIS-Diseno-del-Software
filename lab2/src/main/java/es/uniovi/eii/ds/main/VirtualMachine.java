package es.uniovi.eii.ds.main;

import java.util.ArrayList;
import java.util.List;

public class VirtualMachine {
    private int ip = 0;
    private int[] memory = new int[1024];
    private MyStack stack = new MyStack();
    private List<Instruction> instructions = new ArrayList<>();

    public VirtualMachine(List<Instruction> instructions) {
        this.instructions = instructions;
    }

    public void executeProgram() {
        while (ip < instructions.size()) {
            Instruction ins = instructions.get(ip);
            ins.compute(this);
        }
    }

    public int getIp() { return ip; }
    public void setIp(int ip) { this.ip = ip; }
    public int[] getMemory() { return memory; }
    public MyStack getStack() { return stack; }
    public void setMemory(int address, int value) {this.memory[address] = value;}
}

