import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Service {

    private String fileName = "db.txt";

    public void addStudent(Student student) throws IOException {
        BufferedWriter bw = null;
        try {
            bw = new BufferedWriter(new FileWriter(fileName, true));
            bw.write(student.toString());
            bw.newLine();
        } finally {
            if (bw != null) bw.close();
        }
    }

    public List<Student> getStudents() throws IOException {
        List<Student> students = new ArrayList<Student>();
        BufferedReader br = null;

        try {
            br = new BufferedReader(new FileReader(fileName));
            String line;
            while ((line = br.readLine()) != null) {
                students.add(Student.parse(line));
            }
        } finally {
            if (br != null) br.close();
        }

        return students;
    }

    public Student findStudentByName(String name) throws IOException {
        List<Student> students = getStudents();
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    public void removeStudent(String name) throws IOException {
        List<Student> students = getStudents();
        BufferedWriter bw = null;

        try {
            bw = new BufferedWriter(new FileWriter(fileName));
            for (Student s : students) {
                if (!s.getName().equalsIgnoreCase(name)) {
                    bw.write(s.toString());
                    bw.newLine();
                }
            }
        } finally {
            if (bw != null) bw.close();
        }
    }

    public void updateStudentAge(String name, int newAge) throws IOException {
        List<Student> students = getStudents();
        BufferedWriter bw = null;

        try {
            bw = new BufferedWriter(new FileWriter(fileName));
            for (Student s : students) {
                if (s.getName().equalsIgnoreCase(name)) {
                    s.setAge(newAge);
                }
                bw.write(s.toString());
                bw.newLine();
            }
        } finally {
            if (bw != null) bw.close();
        }
    }
}
