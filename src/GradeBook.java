import java.util.ArrayList;

public class GradeBook {
    private ArrayList<Student> students;

    public GradeBook(){
        students = new ArrayList<Student>();
    }

    /*
     * Adds the student to the arraylist.
     */
    public void addStudent(String name){
        students.add(new Student(name));
    }

    /*
     * Finds the student's grade by averaging scores.
     */
    public double getGradeAvg(Student student){
        int sum = 0;
        int count = 0;

        ArrayList<Integer> scores = student.getScores();

        if(!scores.isEmpty()) {
            for (int s : scores) {
                sum += s;
                count++;
            }

            return (double) sum / count;
        } else{ return 0; }
    }

    /*
     * Assigns a letter grade to the student based on their average.
     */
    public char getLetterGrade(Student student){
        int avg = (int) getGradeAvg(student)/10; // cast the rounded average as an int

        return switch (avg) {
            case 9, 10 -> 'A';
            case 8 -> 'B';
            case 7 -> 'C';
            case 6 -> 'D';
            default -> 'F';

        };
    }

    /*
     * Displays student's base information when scores are available.
     */
    public void displayGrade(Student student){
        if(getGradeAvg(student) != 0){
            System.out.println(student.getName() + " | " + getLetterGrade(student) + " | " + getGradeAvg(student) + "| ");
        }else {
            // This ensures the user knows that this student doesn't have scores.
            System.out.println("No scores are available for this student.");
        }
    }

}

