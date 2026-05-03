import java.util.ArrayList;

public class Student {
    // --- INITIALIZE VARIABLES ---
    protected String name;
    public ArrayList<Integer> scores;

    public Student(String name){
        this.name = name;
        scores = new ArrayList<Integer>();
    }

    /*
     * Simply returns the name of the student.
     */
    public String getName() {
        return name;
    }

    /*
     * Stores a score to the student's 'file' (ArrayList).
     */
    public void addScore(int score){
        scores.add(score);
    }

    /*
     * Retrieves the student's scores.
     */
    public ArrayList<Integer> getScores(){
        return scores;
    }
}

