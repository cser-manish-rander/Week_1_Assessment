/**
 * 
 */
package week_1_assessment_task_2;

/**
 * 
 */


public class Developer extends Employee {

    Developer(String name, int id) {
        super(name, id);
    }

    void work() {
        System.out.println(getName() + " (ID " + getId() + ") is writing code");
    }
}