/**
 * 
 */
package week_1_assessment_task_4;

/**
 * 
 */
public class Machine {

    private int machineId;
    private String machineType;
    private static int totalMachines = 0;

    static {
        System.out.println("Factory Monitoring System Started");
    }

    {
        System.out.println("Machine Object Created");
    }

    Machine(int machineId, String machineType) {
        this.machineId = machineId;
        this.machineType = machineType;
        totalMachines++;
    }

    void displayMachine() {
        System.out.println(machineId + " " + machineType);
    }

    static int getTotalMachines() {
        return totalMachines;
    }
}