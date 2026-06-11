import java.util.ArrayList;

public class AttendanceManager implements Manage<Student>{
    ArrayList<Student> students = new ArrayList<>();


    @Override
    public void add(Student item) {
        students.add(item);
        System.out.println("Sinh viên đã được thêm thành công");
    }

    @Override
    public void update(int index, Student item) {
        if (index >= 0 && index < students.size()) {
            students.set(index, item);
            System.out.println("Sinh viên đã được sửa thành công.");
        } else {
            System.out.println("Không tìm thấy sinh viên.");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < students.size()) {
            students.remove(index);
            System.out.println("Đã xóa thành công sinh viên !");
        } else {
            System.out.println("Không tìm thấy sinh viên.");
        }
    }

    @Override
    public void display() {
        if (students.isEmpty()) {
            System.out.println("Danh sách sinh viên trống.");
            return;
        }

        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i));
        }
    }

    public int findIndexById(String id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }
}
