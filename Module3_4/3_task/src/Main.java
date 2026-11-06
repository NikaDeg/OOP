import java.io.*;

public class Main {
    private final static String FILENAME = "enrollments.ser";

    public static void main(String[] args) {
        File f = new File(FILENAME);
        Student student1 = new Student(1, "Nika", 20);
        Course course = new Course("333", "Math", "teacher");
        Enrollment enrollment1 = new Enrollment(student1, course, "01.01.2026");


        try (ObjectOutputStream objects = new ObjectOutputStream(new FileOutputStream(FILENAME))) {
            objects.writeObject(enrollment1);
        } catch (IOException e) {
            e.printStackTrace();
        }


        if (f.exists() && f.isFile()) {
            try (
                    FileInputStream inputstream = new FileInputStream(FILENAME);
                    ObjectInputStream objects = new ObjectInputStream(inputstream);
            ) {
                enrollment1 = (Enrollment) objects.readObject();
                System.out.println(enrollment1.getStudent().getName() + " " + enrollment1.getCourse().getCourseName() + " " + enrollment1.getEnrollmentDate());
            } catch (Exception e) {
                System.err.println("Reading person: " + e);
            }

        }
    }
}
