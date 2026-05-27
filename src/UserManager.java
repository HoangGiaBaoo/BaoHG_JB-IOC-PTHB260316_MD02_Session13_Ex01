import java.util.LinkedList;
import java.util.Scanner;

public class UserManager {
    static LinkedList<Person> list = new LinkedList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("*************** MENU QUẢN LÝ NGƯỜI DÙNG ***************");
            System.out.println("1. Thêm người dùng");
            System.out.println("2. Xóa người dùng");
            System.out.println("3. Hiển thị danh sách người dùng");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1 -> addUser();
                case 2 -> deleteUser();
                case 3 -> displayUsers();
                case 4 -> { return; }
            }
        }
    }

    static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Vui lòng ko để trống !");
        }
    }

    static void addUser() {
        String name  = readNonEmpty("Nhập tên người dùng:\n");
        String email = readNonEmpty("Nhập email người dùng:\n");
        String phone = readNonEmpty("Nhập số điện thoại người dùng:\n");
        list.add(new Person(name, email, phone));
        System.out.println("Người dùng đã được thêm thành công.");
    }

    static void deleteUser() {
        System.out.print("Nhập email người dùng để xóa:\n");
        String email = sc.nextLine().trim();
        boolean found = list.removeIf(p -> p.email.equals(email));
        System.out.println(found ? "Người dùng đã được xóa thành công." : "Không tìm thấy người dùng!");
    }

    static void displayUsers() {
        System.out.println("Danh sách người dùng:");
        for (Person p : list)
            System.out.println("Tên: " + p.name + ", Email: " + p.email + ", Số điện thoại: " + p.phone);
    }
}
