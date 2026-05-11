public class Main {
    public static void main(String[] args) {

        Student[] students = new Student[10];

        students[0] = new Student("Mofassel", "SE", "ASH", 22, 4.52, 24);
        students[1] = new Student("Doha", "SE", "ASH", 1, 4.92, 21);
        students[2] = new Student("Do", "SE", "MUH", 2, 4.12, 23);
        students[3] = new Student("Doh", "SE", "ASH", 3, 4.42, 26);
        students[4] = new Student("James", "SE", "MUH", 4, 4.52, 21);
        students[5] = new Student("Mofassel", "SE", "ASH", 5, 4.22, 26);
        students[6] = new Student("Ja", "SE", "MUH", 15, 4.32, 24);
        students[7] = new Student("Jas", "SE", "ASH", 10, 4.52, 24);
        students[8] = new Student("Jaes", "SE", "MUH", 25, 4.52, 21);
        students[9] = new Student("Jama", "SE", "ASH", 5, 4.32, 24);

        // 🔥 FIXED CHAIN (safe + proper)
        Comparator c = new NameComparator(
                new AgeComparator(
                        new CGPAComparator()
                )
        );

        System.out.println("Before Sorting...");
        for (Student s : students) {
            System.out.println(s);
        }

        students = c.sort(students);

        System.out.println("\nAfter Sorting...");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}