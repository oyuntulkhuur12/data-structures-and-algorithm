import java.util.LinkedList;

public class Student {
    public String code;
    public float GPA; // computed
    public LinkedList<Lessons> lessons; // or use Chain

    public Student(String code) {
        this.code = code;
        this.lessons = new LinkedList<>();
        this.GPA = 0.0f;
    }

    public void addLesson(Lessons l) {
        lessons.add(l);
    }

    public String getMajorCode() {
        if (code != null && code.length() >= 2) return code.substring(0,2);
        return "";
    }

    public String toString() {
        return code + " GPA:" + GPA;
    }
}

