import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;

class Subject {
    private String code;
    private String name;
    private int credits;
    private LocalDate startDate;

    public Subject(String code, String name, int credits, LocalDate startDate) {
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.startDate = startDate;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "Subject{code='" + code + "', name='" + name + "', credits=" + credits +
                ", startDate=" + startDate.format(formatter) + "}";
    }
}

class SubjectManager {
    private ArrayList<Subject> subjects;

    public SubjectManager() {
        this.subjects = new ArrayList<>();
    }
    public void addSubject(Subject subject) {
        subjects.add(subject);
        System.out.println("Them mon hoc thanh cong.");
    }
    public void deleteSubject(String code) {
        // Su dung removeIf (Java 8+) de xoa ngan gon
        boolean removed = subjects.removeIf(s -> s.getCode().equalsIgnoreCase(code));

        if (removed) {
            System.out.println("Xoa mon hoc thanh cong.");
        } else {
            System.out.println("Loi: Khong tim thay mon hoc voi ma " + code);
        }
    }
    public void showAll() {
        if (subjects.isEmpty()) {
            System.out.println("Danh sach mon hoc trong.");
        } else {
            System.out.println("Danh sach cac mon hoc:");
            for (Subject s : subjects) {
                System.out.println(s);
            }
        }
    }
    public void searchByName(String name) {
        Optional<Subject> result = subjects.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .findFirst(); // Lay ket qua dau tien tim thay

        if (result.isPresent()) {
            System.out.println("Tim thay: " + result.get());
        } else {
            System.out.println("Khong co mon hoc phu hop");
        }
    }
    public void filterByCredits() {
        System.out.println("Cac mon hoc co tin chi > 3:");
        boolean found = false;
        for (Subject s : subjects) {
            if (s.getCredits() > 3) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong co mon hoc nao thoa man.");
        }
    }
    public boolean isCodeExist(String code) {
        for (Subject s : subjects) {
            if (s.getCode().equalsIgnoreCase(code)) {
                return true;
            }
        }
        return false;
    }
}

public class Bai2 {
    private static Scanner scanner = new Scanner(System.in);
    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        SubjectManager manager = new SubjectManager();

        manager.addSubject(new Subject("JAV01", "Lap trinh Java", 4, LocalDate.of(2025, 1, 15)));
        manager.addSubject(new Subject("WEB02", "Thiet ke Web", 3, LocalDate.of(2025, 2, 20)));

        while (true) {
            System.out.println("\n--- QUAN LY MON HOC ---");
            System.out.println("1. Hien thi danh sach mon hoc");
            System.out.println("2. Them mon hoc moi");
            System.out.println("3. Xoa mon hoc");
            System.out.println("4. Tim kiem mon hoc theo ten");
            System.out.println("5. Loc mon hoc theo tin chi (> 3)");
            System.out.println("6. Thoat");
            System.out.print("Chon chuc nang: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    manager.showAll();
                    break;
                case "2":
                    addSubjectUI(manager);
                    break;
                case "3":
                    System.out.print("Nhap ma mon hoc can xoa: ");
                    String codeDel = scanner.nextLine();
                    manager.deleteSubject(codeDel);
                    break;
                case "4":
                    System.out.print("Nhap ten mon hoc can tim: ");
                    String nameSearch = scanner.nextLine();
                    manager.searchByName(nameSearch);
                    break;
                case "5":
                    manager.filterByCredits();
                    break;
                case "6":
                    System.out.println("Ket thuc chuong trinh.");
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }

    private static void addSubjectUI(SubjectManager manager) {
        System.out.print("Nhap ma mon hoc: ");
        String code = scanner.nextLine();

        if (manager.isCodeExist(code)) {
            System.out.println("Loi: Ma mon hoc da ton tai!");
            return;
        }

        System.out.print("Nhap ten mon hoc: ");
        String name = scanner.nextLine();

        int credits = 0;
        while (true) {
            System.out.print("Nhap so tin chi: ");
            try {
                credits = Integer.parseInt(scanner.nextLine());
                if (credits < 0 || credits > 10) {
                    throw new IllegalArgumentException("So tin chi phai trong khoang 0 den 10");
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so nguyen!");
            } catch (IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }

        LocalDate startDate = null;
        while (true) {
            System.out.print("Nhap ngay bat dau (dd/MM/yyyy): ");
            try {
                String dateStr = scanner.nextLine();
                startDate = LocalDate.parse(dateStr, dateFormatter);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Loi: Dinh dang ngay khong hop le. Vui long nhap dd/MM/yyyy");
            }
        }

        Subject s = new Subject(code, name, credits, startDate);
        manager.addSubject(s);
    }
}