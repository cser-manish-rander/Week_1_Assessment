package week_1_assessment_task_1;

import java.util.List;

public class TrainingReport {

    List<Trainee> trainees;

    TrainingReport(List<Trainee> trainees) {
        this.trainees = trainees;
    }

    void generateReport() {

        System.out.println("Trainee Details:");

        Trainee top = null;
        double highest = 0;

        for (Trainee t : trainees) {

            t.displayDetails();
            double score = t.calculateProgressScore();
            System.out.println("Progress Score: " + score);
            System.out.println();

            if (score > highest) {
                highest = score;
                top = t;
            }
        }

        System.out.println("Top Performer:");
        System.out.println(top.name + " with a score of " + highest);
    }
}