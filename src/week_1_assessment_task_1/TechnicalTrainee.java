package week_1_assessment_task_1;

public class TechnicalTrainee extends Trainee {

    int modulesCompleted;

    TechnicalTrainee(String id, String name, String trainingType, int modulesCompleted) {
        super(id, name, trainingType);
        this.modulesCompleted = modulesCompleted;
    }

    double calculateProgressScore() {
        return modulesCompleted * 10.0;
    }
}