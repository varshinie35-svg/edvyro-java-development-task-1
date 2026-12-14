package edvyro.students;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * The rules for student records. No Scanner and no printing here: that keeps the rules easy to test.
 *
 * Rules (from the brief): ID like S001 and unique; name 2 to 50 characters; course B.Tech, BCA or B.Sc.;
 * year 1 to 4; marks 0 to 100.
 */
public class StudentService {
    public static final List<String> COURSES = List.of("B.Tech", "BCA", "B.Sc.");

    private final Map<String, Student> students = new LinkedHashMap<>(); // keeps the order students were added

    /** Check all the rules, then add. Throw ValidationException with a clear message when a rule fails. */
    public void add(Student s) {

    validate(
        s.getId(),
        s.getName(),
        s.getCourse(),
        s.getYear(),
        s.getMarks()
    );

    if (students.containsKey(s.getId())) {
        throw new ValidationException("Student ID already exists.");
    }

    students.put(s.getId(), s);
}

    /** All students in the order they were added. Return a copy so callers cannot change the map. */
    public List<Student> list() {
        return new ArrayList<>(students.values());
    }

    public Optional<Student> findById(String id) {
    return Optional.ofNullable(students.get(id));
}
    /** Students whose name contains the text, ignoring upper and lower case. */
    public List<Student> searchByName(String text) {

    List<Student> result = new ArrayList<>();

    if (text == null) {
        return result;
    }

    for (Student student : students.values()) {

        if (student.getName().toLowerCase()
                .contains(text.trim().toLowerCase())) {

            result.add(student);
        }
    }

    return result;
}

    /** Same rules as add. Unknown ID: ValidationException. The ID itself never changes. */
   public void update(String id, String name, String course, int year, int marks) {

    if (!students.containsKey(id)) {
        throw new ValidationException("Student ID not found.");
    }

    validate(id, name, course, year, marks);

    Student student = students.get(id);

    student.setName(name.trim());
    student.setCourse(course);
    student.setYear(year);
    student.setMarks(marks);
}

    /** Unknown ID: ValidationException. */
    public void delete(String id) {

    if (!students.containsKey(id)) {
        throw new ValidationException("Student ID not found.");
    }

    students.remove(id);
}

/** Average marks; 0.0 when there are no students. */
public double average() {

    if (students.isEmpty()) {
        return 0.0;
    }

    double total = 0;

    for (Student student : students.values()) {
        total += student.getMarks();
    }

    return total / students.size();
}
public int count() {
    return students.size();
}

    /** Up to three students, highest marks first. Equal marks: lower ID first. */
    public List<Student> topThree() {

    List<Student> result = new ArrayList<>(students.values());

    result.sort(
        java.util.Comparator.comparingInt(Student::getMarks)
            .reversed()
            .thenComparing(Student::getId)
    );

    return result.subList(0, Math.min(3, result.size()));
}

    /** One place for every rule. The first rule is done as an example. */
static void validate(String id, String name, String course, int year, int marks) {

    if (id == null || !id.matches("S\\d{3}")) {
        throw new ValidationException("ID must look like S001 (S and three digits).");
    }

    String cleanName = name == null ? "" : name.trim();

    if (cleanName.length() < 2 || cleanName.length() > 50) {
        throw new ValidationException("Name must be 2 to 50 characters.");
    }

    if (course == null || !COURSES.contains(course)) {
        throw new ValidationException("Course must be B.Tech, BCA or B.Sc.");
    }

    if (year < 1 || year > 4) {
        throw new ValidationException("Year must be between 1 and 4.");
    }

    if (marks < 0 || marks > 100) {
        throw new ValidationException("Marks must be between 0 and 100.");
    }
}
}
