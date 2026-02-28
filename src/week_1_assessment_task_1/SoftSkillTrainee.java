package week_1_assessment_task_1;

public class SoftSkillTrainee extends Trainee {

    int sessionsAttended;

    SoftSkillTrainee(String id, String name, String trainingType, int sessionsAttended) {
        super(id, name, trainingType);
        this.sessionsAttended = sessionsAttended;
    }

    double calculateProgressScore() {
        return sessionsAttended * 8.0;
    }
}