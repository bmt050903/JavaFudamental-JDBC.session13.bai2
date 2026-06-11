import java.util.Scanner;

public class Main {
    static AttendanceManager manager = new AttendanceManager();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        do {
            menu();
            System.out.print("Nhập lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    updateStudent();
                    break;
                case 3:
                    deleteStudent();
                    break;
                case 4:
                    manager.display();
                    break;
                case 5:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        }while (true);
    }

    //menu
    public static void menu() {
        System.out.println("*************** MENU QUẢN LÝ ĐIỂM DANH ***************");
        System.out.println("1. Thêm sinh viên");
        System.out.println("2. Sửa sinh viên");
        System.out.println("3. Xóa sinh viên");
        System.out.println("4. Hiển thị danh sách sinh viên");
        System.out.println("5. Thoát");
    }

    //thêm
    public static void addStudent() {
        System.out.println("Nhập id sinh viên: ");
        String id = sc.nextLine();

        System.out.println("Nhâp tên sinh viên: ");
        String name = sc.nextLine();

        Student student = new Student(id, name);
        manager.add(student);
    }

    //sửa
    public static void updateStudent() {
        manager.display();

        System.out.println("Nhập id sinh viên cần sửa:");
        String id = sc.nextLine();

        int index = manager.findIndexById(id);

        if (index == -1) {
            System.out.println("Không tìm thấy sinh viên.");
            return;
        }

        System.out.println("Nhập tên mới sinh viên:");
        String newName = sc.nextLine();

        Student student = new Student(id, newName);
        manager.update(index, student);
    }

    //xóa
    public static void deleteStudent() {
        manager.display();

        System.out.println("Nhập id sinh viên cần xóa:");
        String id = sc.nextLine();

        int index = manager.findIndexById(id);

        if (index == -1) {
            System.out.println("Không tìm thấy sinh viên.");
            return;
        }

        manager.delete(index);
    }
}
