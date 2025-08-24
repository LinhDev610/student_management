import java.util.ArrayList;
import java.util.List;

/// Xử lý CRUD và quản lý danh sách
public class StudentManager {
    private List<Student> students = new ArrayList<>();

    // add student
    public void addStudent(Student student) {
        students.add(student);
    }

    // display students
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
        }
    }

    // find student by id
    public Student findById(String id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        return null;
    }

    // Update student
    public boolean updateStudent(String id, String newName, int newAge, double newGpa) {
        Student student = findById(id);
        if (student != null) {
            student.setName(newName);
            student.setAge(newAge);
            student.setGpa(newGpa);
            return true;
        }
        return false;
    }

    // delete Student
    public boolean deleteStudent(String id) {
        Student student = findById(id);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}
