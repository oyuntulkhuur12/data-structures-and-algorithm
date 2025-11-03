import java.io.*;
import java.util.*;

public class Registration {
    public ArrayList<Student> studentList;
    public ArrayList<Subject> subjectList;
    public ArrayList<Major> majorList;

    public Registration() {
        studentList = new ArrayList<>();
        subjectList = new ArrayList<>();
        majorList = new ArrayList<>();
    }

    public void loadSubjects(String fileName) throws IOException {
        BufferedReader input = new BufferedReader(new FileReader(fileName));
        String line;
        while ((line = input.readLine()) != null) {
            String[] values = line.split("/");
            if (values.length >= 3) {
                String code = values[0];
                String name = values[1];
                float credit = Float.parseFloat(values[2]);
                subjectList.add(new Subject(code, name, credit));
            }
        }
        input.close();
    }

    public void loadMajors(String fileName) throws IOException {
        BufferedReader input = new BufferedReader(new FileReader(fileName));
        String line;
        while ((line = input.readLine()) != null) {
            String[] values = line.split("/");
            if (values.length >= 2) {
                majorList.add(new Major(values[0], values[1]));
            }
        }
        input.close();
    }

    public void loadExams(String fileName) throws IOException {
        BufferedReader input = new BufferedReader(new FileReader(fileName));
        String line;
        while ((line = input.readLine()) != null) {
            String[] values = line.split("/");
            if (values.length >= 3) {
                String studentCode = values[0];
                String subjectCode = values[1];
                int score = Integer.parseInt(values[2]);

                Subject subj = findSubjectByCode(subjectCode);
                if (subj == null) {
                    System.out.println("Unknown subject in Exams.txt: " + subjectCode);
                    continue;
                }

                Student st = findStudentByCode(studentCode);
                if (st == null) {
                    st = new Student(studentCode);
                    studentList.add(st);
                }

                float gp = convertToGPA(score);
                Lessons l = new Lessons(subj, score, gp);
                st.addLesson(l);
            }
        }
        input.close();

        for (Student s : studentList) computeStudentGPA(s);
    }

    private Subject findSubjectByCode(String code) {
        for (Subject s : subjectList) if (s.code.equals(code)) return s;
        return null;
    }

    private Student findStudentByCode(String code) {
        for (Student s : studentList) if (s.code.equals(code)) return s;
        return null;
    }

    public float convertToGPA(int score) {
        if (score >= 90) return 4.0f;
        else if (score >= 80) return 3.5f;
        else if (score >= 70) return 3.0f;
        else if (score >= 60) return 2.5f;
        else return 0.0f;
    }

    public void computeStudentGPA(Student s) {
        float num = 0f;
        float den = 0f;
        for (Lessons l : s.lessons) {
            num += l.gradePoint * l.learned.credit;
            den += l.learned.credit;
        }
        s.GPA = (den == 0) ? 0f : (num / den);
    }

    public void showAllSubjects() {
        System.out.println("=== Subjects ===");
        for (Subject s : subjectList) System.out.println(s);
    }

    public void showAllMajors() {
        System.out.println("=== Majors ===");
        for (Major m : majorList) System.out.println(m);
    }

    public void showOverallAverageGPA() {
        float sum = 0f;
        if (studentList.isEmpty()) { System.out.println("No students."); return; }
        for (Student s : studentList) sum += s.GPA;
        System.out.println("Overall average GPA: " + (sum / studentList.size()));
    }

    public void showStudentsWith3OrMoreF() {
        System.out.println("=== Students with 3 or more F ===");
        for (Student s : studentList) {
            int failCount = 0;
            for (Lessons l : s.lessons) if (l.gradePoint == 0.0f) failCount++;
            if (failCount >= 3) System.out.println(s.code + " fails:" + failCount);
        }
    }

    public void showGradesBySubject() {
        System.out.println("=== Grades by subject ===");
        for (Subject subj : subjectList) {
            System.out.println("Subject: " + subj.code + " - " + subj.name);
            for (Student s : studentList) {
                for (Lessons l : s.lessons) {
                    if (l.learned.code.equals(subj.code)) {
                        System.out.println("  " + s.code + " score:" + l.score + " gp:" + l.gradePoint);
                    }
                }
            }
        }
    }

    public void showGradesByMajor() {
        System.out.println("=== Grades by major ===");
        for (Major m : majorList) {
            System.out.println("Major: " + m.code + " - " + m.name);
            for (Student s : studentList) {
                if (s.getMajorCode().equals(m.code)) {
                    System.out.println("  Student: " + s.code + " GPA:" + s.GPA);
                    for (Lessons l : s.lessons) {
                        System.out.println("    " + l.learned.code + " " + l.score + " gp:" + l.gradePoint);
                    }
                }
            }
        }
    }
}
