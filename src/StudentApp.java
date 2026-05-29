import java.util.*; // Імпорт усього пакету утиліт

// Клас Student — варіант 14
// Поля: Прізвище, Студентський квиток, Курс, Країна, Стать, Середній бал
class Student {
    private String surname;         // Прізвище
    private String studentCard;     // Студентський квиток
    private int course;             // Курс (1–6)
    private String country;         // Країна
    private String gender;          // Стать ("Чоловіча" або "Жіноча")
    private double gpa;             // Середній бал (0.0 – 5.0)

    // Конструктор
    public Student(String surname, String studentCard, int course,
                   String country, String gender, double gpa) {
        //
        setSurname(surname);
        setStudentCard(studentCard);
        setCourse(course);
        setCountry(country);
        setGender(gender);
        setGpa(gpa);
    }

    // Сетери з валідацією
    public void setSurname(String surname) {
        if (surname == null || surname.isBlank())
            throw new IllegalArgumentException("Прізвище не може бути порожнім.");
        this.surname = surname.trim();
    }

    public void setStudentCard(String studentCard) {
        if (studentCard == null || studentCard.isBlank())
            throw new IllegalArgumentException("Номер студентського квитка не може бути порожнім.");
        this.studentCard = studentCard.trim();
    }

    public void setCourse(int course) {
        if (course < 1 || course > 6)
            throw new IllegalArgumentException("Курс має бути від 1 до 6, отримано: " + course);
        this.course = course;
    }

    public void setCountry(String country) {
        if (country == null || country.isBlank())
            throw new IllegalArgumentException("Країна не може бути порожньою.");
        this.country = country.trim();
    }

    public void setGender(String gender) {
        if (!gender.equalsIgnoreCase("Чоловіча") && !gender.equalsIgnoreCase("Жіноча"))
            throw new IllegalArgumentException("Стать має бути 'Чоловіча' або 'Жіноча', отримано: " + gender);
        this.gender = gender;
    }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 5.0)
            throw new IllegalArgumentException("Середній бал має бути від 0.0 до 5.0, отримано: " + gpa);
        this.gpa = gpa;
    }

    // Гетери для читання приватних полів
    public String getSurname()     { return surname; }
    public String getStudentCard() { return studentCard; }
    public int    getCourse()      { return course; }
    public String getCountry()     { return country; }
    public String getGender()      { return gender; }
    public double getGpa()         { return gpa; }

    // Перевіряє чи є студент відмінником (середній бал >= 4.5)
    public boolean isHonorStudent() {
        return gpa >= 4.5;
    }

    // Перевіряє чи є студент іноземцем (не з України)
    public boolean isForeign() {
        return !country.equalsIgnoreCase("Україна"); // Повертає true, якщо країна не є "Україна".
    }

    // Перевіряє чи навчається студент лише на добре і відмінно (середній бал >= 4.0)
    public boolean isGoodAndExcellent() {
        return gpa >= 4.0;
    }

    @Override // Перевизначається метод toString()
    public String toString() {
        return String.format("%-40s %-12s %6d  %-40s %-10s  %.2f",
                surname, studentCard, course, country, gender, gpa);
    }
}

//  Головний клас
public class StudentApp {

    // Заголовок таблиці
    private static final String TABLE_HEADER = // Константа
            String.format("%-40s %-12s %-6s  %-40s %-10s  %s",
                    "Прізвище", "Студ. квиток", "Курс", "Країна", "Стать", "Сер. бал");
    private static final String TABLE_LINE = "─".repeat(80);

    // Виведення таблиці
    private static void printTable(List<Student> list) {
        if (list.isEmpty()) {
            System.out.println("  [Дані відсутні за заданим критерієм пошуку]");
            return;
        }
        System.out.println(TABLE_LINE);
        System.out.println(TABLE_HEADER);
        System.out.println(TABLE_LINE);
        for (Student s : list) System.out.println(s); // Цикл який перебирає кожний елемент списку
        // Автоматично викликається перевизначений метод toString()
        System.out.println(TABLE_LINE);
        System.out.printf("  Знайдено: %d запис(ів)%n", list.size()); // Друкує кількість елементів у списку за шаблоном
    }

    //  Завдання 1: метод який отримує список відмінників 2-го курсу
    public static List<Student> getHonorStudents2ndCourse(Student[] arr) {
        List<Student> result = new ArrayList<>();
        for (Student s : arr) {
            if (s.getCourse() == 2 && s.isHonorStudent())
                result.add(s);
        }
        return result;
    }

    //  Завдання 2: метод який отримує список ін. студентів, які навчаються на добре та відмінно (GPA >= 4.0)
    public static List<Student> getForeignGoodStudents(Student[] arr) {
        List<Student> result = new ArrayList<>();
        for (Student s : arr) {
            if (s.isForeign() && s.isGoodAndExcellent())
                result.add(s);
        }
        return result;
    }

    // Введення рядка
    private static String readString(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String val = sc.nextLine().trim();
            if (!val.isEmpty()) return val;
            System.out.println("  [Помилка] Значення не може бути порожнім. Повторіть введення.");
        }
    }

    // Введення цілого числа з діапазоном
    private static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = Integer.parseInt(sc.nextLine().trim());
                if (val < min || val > max)
                    throw new IllegalArgumentException(
                            "Значення поза допустимим діапазоном [" + min + ", " + max + "].");
                return val;
            } catch (NumberFormatException e) {
                System.out.println("  [Помилка] Введіть ціле число. Деталі: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("  [Помилка] " + e.getMessage() + " Повторіть введення.");
            }
        }
    }

    // Введення числа з плаваючою точкою
    private static double readDouble(Scanner sc, String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            try {
                double val = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
                if (val < min || val > max)
                    throw new IllegalArgumentException(
                            "Значення поза допустимим діапазоном [" + min + ", " + max + "].");
                return val;
            } catch (NumberFormatException e) {
                System.out.println("  [Помилка] Введіть число (наприклад: 4.5). Деталі: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("  [Помилка] " + e.getMessage() + " Повторіть введення.");
            }
        }
    }

    // Введення статі
    private static String readGender(Scanner sc) {
        while (true) {
            System.out.print("  Стать (1 - Чоловіча / 2 - Жіноча): ");
            String input = sc.nextLine().trim();
            if (input.equals("1")) return "Чоловіча";
            if (input.equals("2")) return "Жіноча";
            System.out.println("  [Помилка] Введіть 1 або 2. Повторіть введення.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║          ВАРІАНТ 14 — КЛАС «СТУДЕНТ»             ║");
        System.out.println("╚══════════════════════════════════════════════════╝");

        // ── Вибір джерела даних ──
        System.out.println("\nОберіть спосіб заповнення масиву:");
        System.out.println("  1 — Ввести вручну");
        System.out.println("  2 — Згенерувати автоматично (демо-дані)");
        int mode = readInt(sc, "Ваш вибір: ", 1, 2);

        Student[] students;

        if (mode == 2) {
            // ── Демо-дані ──
            students = new Student[]{
                    new Student("Іваненко",   "СТ-2024-001", 2, "Україна",  "Чоловіча", 4.9),
                    new Student("Петренко",   "СТ-2024-002", 2, "Україна",  "Жіноча",   4.7),
                    new Student("Wang Lei",   "СТ-2024-003", 3, "Китай",    "Чоловіча", 4.2),
                    new Student("Коваль",     "СТ-2024-004", 1, "Україна",  "Жіноча",   3.8),
                    new Student("Ali Hassan", "СТ-2024-005", 2, "Єгипет",   "Чоловіча", 4.6),
                    new Student("Бондаренко", "СТ-2024-006", 2, "Україна",  "Чоловіча", 3.5),
                    new Student("Kim Minji",  "СТ-2024-007", 4, "Корея",    "Жіноча",   4.8),
                    new Student("Мельник",    "СТ-2024-008", 3, "Україна",  "Жіноча",   4.1),
                    new Student("Patel Raj",  "СТ-2024-009", 2, "Індія",    "Чоловіча", 3.9),
                    new Student("Ткаченко",   "СТ-2024-010", 2, "Україна",  "Жіноча",   4.5),
            };
            System.out.println("\n✔ Демо-дані успішно завантажено (10 студентів).");
        } else {
            // ── Ручне введення ──
            int n = readInt(sc, "\nКількість студентів (від 5 до 20): ", 5, 20);
            students = new Student[n];

            for (int i = 0; i < n; i++) {
                System.out.printf("%n--- Студент #%d ---%n", i + 1);
                boolean created = false;
                while (!created) {
                    try {
                        String surname     = readString(sc, "  Прізвище: ");
                        String card        = readString(sc, "  Студентський квиток: ");
                        int    course      = readInt(sc, "  Курс (1–6): ", 1, 6);
                        String country     = readString(sc, "  Країна: ");
                        String gender      = readGender(sc);
                        double gpa         = readDouble(sc, "  Середній бал (0.0–5.0): ", 0.0, 5.0);

                        students[i] = new Student(surname, card, course, country, gender, gpa);
                        created = true;
                    } catch (IllegalArgumentException e) {
                        System.out.println("  [Помилка створення об'єкта] " + e.getMessage());
                        System.out.println("  Повторіть введення даних для цього студента.");
                    }
                }
            }
        }

        // ── Виведення всіх даних ──
        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║            СПИСОК УСІХ СТУДЕНТІВ                ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        printTable(Arrays.asList(students));

        // ── Меню запитів ──
        boolean running = true;
        while (running) {
            System.out.println("\n╔══════════════════════════════════════════════════╗");
            System.out.println("║                    ПОШУК                        ║");
            System.out.println("║  1 — Відмінники 2-го курсу                      ║");
            System.out.println("║  2 — Іноземні студенти (лише добре і відмінно)  ║");
            System.out.println("║  0 — Вихід                                      ║");
            System.out.println("╚══════════════════════════════════════════════════╝");

            int choice = readInt(sc, "Оберіть дію: ", 0, 2);

            switch (choice) {
                case 1 -> {
                    System.out.println("\n>>> Відмінники (ГПА ≥ 4.5) на 2-му курсі:");
                    List<Student> res1 = getHonorStudents2ndCourse(students);
                    printTable(res1);
                }
                case 2 -> {
                    System.out.println("\n>>> Іноземні студенти, які навчаються тільки на добре і відмінно (ГПА ≥ 4.0):");
                    List<Student> res2 = getForeignGoodStudents(students);
                    printTable(res2);
                }
                case 0 -> running = false;
            }
        }

        System.out.println("\nПрограму завершено. До побачення!");
        sc.close();
    }
}