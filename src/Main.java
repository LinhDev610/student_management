import javax.tools.ForwardingJavaFileManager;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.setStudents(FileHandle.readFromFile());

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== QUẢN LÝ SINH VIÊN ===");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Sửa sinh viên");
            System.out.println("4. Xóa sinh viên");
            System.out.println("5. Tìm sinh viên theo ID");
            System.out.println("6. Lưu vào file");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("ID: ");
                    String id = sc.nextLine().trim();
                    System.out.print("Tên: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Tuổi: ");
                    int age = sc.nextInt();
                    System.out.print("GPA: ");
                    double gpa = sc.nextDouble();
                    manager.addStudent(new Student(id, name, age, gpa));
                }
                case 2 -> manager.displayStudents();
                case 3 -> {
                    System.out.print("Nhập ID cần sửa: ");
                    String id = sc.nextLine().trim();
                    System.out.print("Nhập tên mới: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Nhập tuổi mới: ");
                    int age = sc.nextInt();
                    System.out.print("Nhập GPA mới: ");
                    double gpa = sc.nextDouble();
                    sc.nextLine();
                    if (manager.updateStudent(id, name, age, gpa)) {
                        System.out.println("Cập nhật thành công!");
                    } else {
                        System.out.println("Không tìm thấy sinh viên!");
                    }
                }
                case 4 -> {
                    System.out.print("Nhập ID cần xóa: ");
                    String id = sc.nextLine().trim();
                    if (manager.deleteStudent(id)) {
                        System.out.println("Xóa thành công!");
                    } else {
                        System.out.println("Không tìm thấy sinh viên!");
                    }
                }
                case 5 -> {
                    System.out.print("Nhập ID cần tìm: ");
                    String id = sc.nextLine().trim();
                    Student s = manager.findById(id);
                    if (s != null) System.out.println(s);
                    else System.out.println("Không tìm thấy sinh viên!");
                }
                case 6 -> {
                    FileHandle.writeToFile(manager.getStudents());
                    System.out.println("Đã lưu vào file!");
                }
                case 0 -> {
                    FileHandle.writeToFile(manager.getStudents());
                    System.out.println("Thoát chương trình!");
                    System.exit(0);
                }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }
}