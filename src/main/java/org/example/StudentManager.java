import java.util.*;

class Student {
    private String id;
    private String name;
    private double grade;

    public Student(String id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getGrade() { return grade; }

    public void setName(String name) { this.name = name; }
    public void setGrade(double grade) { this.grade = grade; }

    public String getRank() {
        if (grade >= 8.0) return "Giỏi";
        else if (grade >= 6.5) return "Khá";
        else if (grade >= 5.0) return "Trung bình";
        else return "Yếu";
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + grade + " - " + getRank();
    }
}

public class StudentManager {
    private static List<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // ================= CRUD =================
    public static void addStudent() {
        System.out.print("Nhập ID: ");
        String id = scanner.nextLine();
        System.out.print("Nhập tên: ");
        String name = scanner.nextLine();
        System.out.print("Nhập điểm: ");
        double grade = Double.parseDouble(scanner.nextLine());
        students.add(new Student(id, name, grade));
        System.out.println("✔️ Thêm sinh viên thành công.");
    }

    public static void deleteStudentById() {
        System.out.print("Nhập ID sinh viên cần xoá: ");
        String id = scanner.nextLine();
        boolean removed = students.removeIf(s -> s.getId().equals(id));
        System.out.println(removed ? "✔️ Xoá thành công." : "❌ Không tìm thấy.");
    }

    public static void updateStudent() {
        System.out.print("Nhập ID cần sửa: ");
        String id = scanner.nextLine();
        for (Student s : students) {
            if (s.getId().equals(id)) {
                System.out.print("Nhập tên mới: ");
                s.setName(scanner.nextLine());
                System.out.print("Nhập điểm mới: ");
                s.setGrade(Double.parseDouble(scanner.nextLine()));
                System.out.println("✔️ Cập nhật thành công.");
                return;
            }
        }
        System.out.println("❌ Không tìm thấy sinh viên.");
    }

    // ============ Merge Sort ============
    public static void mergeSort(List<Student> list, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(list, left, mid);
            mergeSort(list, mid + 1, right);
            merge(list, left, mid, right);
        }
    }

    public static void merge(List<Student> list, int left, int mid, int right) {
        List<Student> leftList = new ArrayList<>(list.subList(left, mid + 1));
        List<Student> rightList = new ArrayList<>(list.subList(mid + 1, right + 1));
        int i = 0, j = 0, k = left;
        while (i < leftList.size() && j < rightList.size()) {
            if (leftList.get(i).getId().compareTo(rightList.get(j).getId()) <= 0) {
                list.set(k++, leftList.get(i++));
            } else {
                list.set(k++, rightList.get(j++));
            }
        }
        while (i < leftList.size()) list.set(k++, leftList.get(i++));
        while (j < rightList.size()) list.set(k++, rightList.get(j++));
    }

    // ============ Binary Search ============
    public static void searchById() {
        if (students.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }

        System.out.print("Nhập ID cần tìm: ");
        String targetId = scanner.nextLine();

        mergeSort(students, 0, students.size() - 1); // Sort before binary search

        int left = 0, right = students.size() - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            int cmp = students.get(mid).getId().compareTo(targetId);
            if (cmp == 0) {
                System.out.println("🔍 Tìm thấy: " + students.get(mid));
                return;
            } else if (cmp < 0) left = mid + 1;
            else right = mid - 1;
        }
        System.out.println("❌ Không tìm thấy sinh viên.");
    }

    public static void displayAll() {
        if (students.isEmpty()) {
            System.out.println("Danh sách sinh viên trống.");
            return;
        }

        mergeSort(students, 0, students.size() - 1);
        System.out.println("📋 Danh sách sinh viên (sắp xếp theo ID):");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // ============ Menu =============
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n==== MENU QUẢN LÝ SINH VIÊN ====");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Xoá sinh viên theo ID");
            System.out.println("3. Cập nhật sinh viên");
            System.out.println("4. Tìm kiếm theo ID");
            System.out.println("5. Hiển thị tất cả sinh viên");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": addStudent(); break;
                case "2": deleteStudentById(); break;
                case "3": updateStudent(); break;
                case "4": searchById(); break;
                case "5": displayAll(); break;
                case "0": System.out.println("👋 Thoát chương trình."); return;
                default: System.out.println("❌ Lựa chọn không hợp lệ.");
            }
        }
    }
}



