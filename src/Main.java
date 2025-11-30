import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static BookRepository bookRepo = new BookRepository();
    private static StudentRepository studentRepo = new StudentRepository();
    private static LoanRepository loanRepo = new LoanRepository();

    public static void main(String[] args) {
        Database.createTables();

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n===== SmartLibrary =====");
            System.out.println("1 - Kitap Ekle");
            System.out.println("2 - Kitapları Listele");
            System.out.println("3 - Öğrenci Ekle");
            System.out.println("4 - Öğrencileri Listele");
            System.out.println("5 - Kitap Ödünç Ver");
            System.out.println("6 - Ödünç Listele");
            System.out.println("7 - Kitap Teslim Al");
            System.out.println("0 - Çıkış");
            System.out.print("Seçim: ");

            String secim = scanner.nextLine();

            switch (secim) {
                case "1":
                    addBook();
                    break;
                case "2":
                    listBooks();
                    break;
                case "3":
                    addStudent();
                    break;
                case "4":
                    listStudents();
                    break;
                case "5":
                    borrowBook();
                    break;
                case "6":
                    listLoans();
                    break;
                case "7":
                    returnBook();
                    break;
                case "0":
                    isRunning = false;
                    break;
                default:
                    System.out.println("Geçersiz tuş.");
            }
        }
    }

    private static void addBook() {
        System.out.print("Kitap adı: ");
        String title = scanner.nextLine();
        System.out.print("Yazar: ");
        String author = scanner.nextLine();
        System.out.print("Basım yılı: ");
        int year = Integer.parseInt(scanner.nextLine());

        bookRepo.add(new Book(title, author, year));
    }

    private static void listBooks() {
        for (Book b : bookRepo.getAll()) {
            System.out.println(b);
        }
    }

    private static void addStudent() {
        System.out.print("Öğrenci adı: ");
        String name = scanner.nextLine();
        System.out.print("Bölüm: ");
        String department = scanner.nextLine();

        studentRepo.add(new Student(name, department));
    }

    private static void listStudents() {
        for (Student s : studentRepo.getAll()) {
            System.out.println(s);
        }
    }

    private static void borrowBook() {
        System.out.println("\n--- Kitap Seç ---");
        listBooks();
        System.out.print("Kitap ID: ");
        int bookId = Integer.parseInt(scanner.nextLine());

        System.out.println("\n--- Öğrenci Seç ---");
        listStudents();
        System.out.print("Öğrenci ID: ");
        int studentId = Integer.parseInt(scanner.nextLine());

        String date;
        while (true) {
            System.out.print("Tarih (gg-aa-yyyy): ");
            date = scanner.nextLine();
            if (isValidDate(date)) {
                break;
            }
            System.out.println("Hatalı format! Örnek: 12-03-2025");
        }

        if (loanRepo.isBookBorrowed(bookId)) {
            System.out.println("Bu kitap zaten ödünçte, teslim edilmeden tekrar verilemez!");
            return;
        }

        loanRepo.borrowBook(new Loan(bookId, studentId, date));
    }

    private static void listLoans() {
    for (Loan l : loanRepo.getAll()) {
        Book b = bookRepo.getById(l.getBookId());
        Student s = studentRepo.getById(l.getStudentId());

        String bookText = String.valueOf(l.getBookId());
        if (b != null) {
            bookText = l.getBookId() + " - " + b.getTitle();
        }

        String studentText = String.valueOf(l.getStudentId());
        if (s != null) {
            studentText = l.getStudentId() + " - " + s.getName();
        }

        String line = l.getId()
                + " | Book: " + bookText
                + " | Student: " + studentText
                + " | Borrowed: " + l.getDateBorrowed();

        if (l.getDateReturned() != null) {
            line += " | Returned: " + l.getDateReturned();
        }

        System.out.println(line);
        }
    }


    private static void returnBook() {
        System.out.println("\n--- Ödünç Kayıtları ---");
        listLoans();

        System.out.print("Teslim edilecek ödünç ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        String date;
        while (true) {
            System.out.print("Teslim Tarihi (gg-aa-yyyy): ");
            date = scanner.nextLine();
            if (isValidDate(date)) {
                break;
            }
            System.out.println("Hatalı format! Örnek: 12-03-2025");
        }

        loanRepo.returnBook(id, date);
    }

    private static boolean isValidDate(String date) {
        return date.matches("\\d{2}-\\d{2}-\\d{4}");
    }
}
