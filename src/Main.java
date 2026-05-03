public class Main {
    public static void main(String[] args){
        // Create new objects
        Student m_student = new Student("Railya");
        GradeBook m_gradeBook = new GradeBook();

        // Add scores so we can value the grade
        m_student.addScore(90);
        m_student.addScore(95);
        m_student.addScore(89);

        // Outputs the student's grade
        m_gradeBook.addStudent(m_student.getName());
        m_gradeBook.displayGrade(m_student);
    }
}
