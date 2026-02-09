package main;

import java.util.ArrayList;

public class Factory {
    private ArrayList<Machine> machines = new ArrayList<>();
   
    private String name;


    public Factory(String name) {
        this.name = name;
        
    }

    public void addMachine(Machine machine) {
        machines.add(machine);

    }

    

    public ArrayList<Machine> getMachines() {
        return machines;


    }

    public String getName() {
        return name;
    }


}
