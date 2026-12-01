class StudentDemo {
    public static void main(String[] args) {
        try {
            Student[] students = {
                new LectureStudent("S101", "Mia", 80, 90),
                new LabStudent("S102", "Leo", 85, 95)
            };

            for (Student student : students) {
                System.out.println(student.getStudentId() + " | " + student.getName() + " | "
                        + String.format("%.2f", student.calculateGrade()) + student.getGradeDetails());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

abstract class Student {
    private String studentId;
    private String name;

    public Student(String studentId, String name) {
        setStudentId(studentId);
        setName(name);
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public void setStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }
        this.studentId = studentId.trim();
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    protected int checkScore(int score, String scoreName) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException(scoreName + " must be from 0 to 100.");
        }
        return score;
    }

    public abstract double calculateGrade();

    public String getGradeDetails() {
        return "";
    }
}

class LectureStudent extends Student {
    private static final double QUIZ_WEIGHT = 0.40;
    private static final double EXAM_WEIGHT = 0.60;

    private int quizScore;
    private int examScore;

    public LectureStudent(String studentId, String name, int quizScore, int examScore) {
        super(studentId, name);
        setQuizScore(quizScore);
        setExamScore(examScore);
    }

    public int getQuizScore() {
        return quizScore;
    }

    public int getExamScore() {
        return examScore;
    }

    public void setQuizScore(int quizScore) {
        this.quizScore = checkScore(quizScore, "Quiz score");
    }

    public void setExamScore(int examScore) {
        this.examScore = checkScore(examScore, "Exam score");
    }

    @Override
    public double calculateGrade() {
        return quizScore * QUIZ_WEIGHT + examScore * EXAM_WEIGHT;
    }

    @Override
    public String getGradeDetails() {
        return " (quiz " + quizScore + ", exam " + examScore + ")";
    }
}

class LabStudent extends Student {
    private static final double ACTIVITY_WEIGHT = 0.50;
    private static final double PRACTICAL_WEIGHT = 0.50;

    private int activityScore;
    private int practicalScore;

    public LabStudent(String studentId, String name, int activityScore, int practicalScore) {
        super(studentId, name);
        setActivityScore(activityScore);
        setPracticalScore(practicalScore);
    }

    public int getActivityScore() {
        return activityScore;
    }

    public int getPracticalScore() {
        return practicalScore;
    }

    public void setActivityScore(int activityScore) {
        this.activityScore = checkScore(activityScore, "Activity score");
    }

    public void setPracticalScore(int practicalScore) {
        this.practicalScore = checkScore(practicalScore, "Practical score");
    }

    @Override
    public double calculateGrade() {
        return activityScore * ACTIVITY_WEIGHT + practicalScore * PRACTICAL_WEIGHT;
    }

    @Override
    public String getGradeDetails() {
        return " (activity " + activityScore + ", practical " + practicalScore + ")";
    }
}
