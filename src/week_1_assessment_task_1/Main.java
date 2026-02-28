package week_1_assessment_task_1;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Trainee> list = new ArrayList<>();

        list.add(new TechnicalTrainee("T01", "Amit", "Technical", 12));
        list.add(new SoftSkillTrainee("T02", "Neha", "Soft Skill", 15));
        list.add(new TechnicalTrainee("T03", "Rohit", "Technical", 9));
        list.add(new SoftSkillTrainee("T04", "Sneha", "Soft Skill", 20));

        TrainingReport report = new TrainingReport(list);
        report.generateReport();
    }
}