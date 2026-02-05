abstract class Moderation {
    abstract int applyModeration(int marks);
}

class AttendanceModeration extends Moderation {
    @Override
    int applyModeration(int marks) {
        return marks + 2;
    }
}

class DifficultyModeration extends Moderation {
    @Override
    int applyModeration(int marks) {
        return marks + 5;
    }
}

class ManualModeration extends Moderation {
    @Override
    int applyModeration(int marks) {
        return marks; 
    }
}


abstract class EvaluationEngine{

    Moderation moderation;

    public EvaluationEngine(Moderation moderation){
        this.moderation=moderation;
    }

  

    public void evaluateStudent(int theory,int lab){
        System.out.println("Collect theory marks :" + theory);
        System.out.println("Collect the lab Marks" + lab);

        int total=calculateTotal(theory, lab);
        total=moderation.applyModeration(total);
        String grade=generateGrade(total);

        System.out.println("Total Marks : " +total);
        System.out.println("Grade " +grade);
    }

    abstract int calculateTotal(int theory, int lab);
    abstract String generateGrade(int total);
}




class BTechEvaluation extends EvaluationEngine{

    public BTechEvaluation(Moderation moderation){
        super(moderation);
    }

    int calculateTotal(int theory,int lab){
        return (int)(0.7*theory +0.3*lab);
    }
    String gereString(int total){
        if(total>=85)return "A+";
        if(total>=75)return "A";
        return "C";
    }
}


class MCAEvaluation extends EvaluationEngine {

    public MCAEvaluation(Moderation moderation) {
        super(moderation);
    }

    int calculateTotal(int theory, int lab) {
        return (theory + lab) / 2;
    }

    String generateGrade(int total) {
        if(total >= 75) return "Distinction";
        if(total >= 50) return "Pass";
        return "Fail";
    }
}


class PhDEvaluation extends EvaluationEngine {

    public PhDEvaluation(Moderation moderation) {
        super(moderation);
    }

    int calculateTotal(int theory, int lab) {
        return theory; 
    }

    String generateGrade(int total) {
        return total >= 70 ? "Qualified" : "Not Qualified";
    }
}


public class Evaluation {
    public static void main(String[] args) {

        EvaluationEngine engine1 =
                new BTechEvaluation(new AttendanceModeration());
        engine1.evaluateStudent(80, 70);

        System.out.println();

        EvaluationEngine engine2 =
                new MCAEvaluation(new DifficultyModeration());
        engine2.evaluateStudent(60, 65);

        System.out.println();

        EvaluationEngine engine3 =
                new PhDEvaluation(new ManualModeration());
        engine3.evaluateStudent(75, 0);
    }
}