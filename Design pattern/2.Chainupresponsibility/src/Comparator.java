public abstract class Comparator {
    protected Comparator nextComparator;

    public Comparator(Comparator nextComparator) {
        this.nextComparator = nextComparator;
    }

    public Comparator() {
        this.nextComparator = null;
    }

    public abstract int compare(Student s1, Student s2);

    public Student[] sort(Student[] students) {
        for (int i = 0; i < students.length; i++) {
            for (int j = i + 1; j < students.length; j++) {
                int comparedValue = compare(students[i], students[j]);
                if (comparedValue > 0) {
                    Student temp = students[i];
                    students[i] = students[j];
                    students[j] = temp;
                }
            }
        }
        return students;
    }
}

class RollComparator extends Comparator {
    public RollComparator(Comparator nextComparator) {
        super(nextComparator);
    }

    public RollComparator() {}
    @Override
    public int compare(Student s1, Student s2) {
        if (s1.roll-s2.roll == 0 && nextComparator != null) {
            return nextComparator.compare(s1, s2);
        }
        return s1.roll-s2.roll;
    }
}

class NameComparator extends Comparator {
    public NameComparator(Comparator nextComparator) {
        super(nextComparator);
    }
    public NameComparator() {}
    @Override
    public int compare(Student s1, Student s2) {
        if (s1.name.compareTo(s2.name) == 0 && nextComparator != null) {
            return nextComparator.compare(s1, s2);
        }
        return s1.name.compareTo(s2.name);
    }
}

class AgeComparator extends Comparator {
    public AgeComparator(Comparator nextComparator) {
        super(nextComparator);
    }
    public AgeComparator() {}

    @Override
    public int compare(Student s1, Student s2) {
        if (s1.age == s2.age && nextComparator != null) {
            return nextComparator.compare(s1, s2);
        }
        return s1.age-s2.age;
    }
}

class CGPAComparator extends Comparator {
    public CGPAComparator(Comparator nextComparator) {
        super(nextComparator);
    }
    public CGPAComparator() {}

    @Override
    public int compare(Student s1, Student s2) {
        if (s1.cgpa == s2.cgpa && nextComparator != null) {
            return nextComparator.compare(s1, s2);
        }
        if (s1.cgpa-s2.cgpa > 0) return 1;
        if (s1.cgpa-s2.cgpa < 0) return -1;
        return 0;
    }
}
