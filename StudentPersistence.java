import java.io.*;

/**
 * 1. Design a Student class implementing Serializable.
 */
class Student implements Serializable {
    // 4. serialVersionUID: Importance
    // This acts as a version ID. If you change the class (e.g., add a field) 
    // without changing this ID, the JVM can still attempt to deserialize 
    // older saved versions of the object.
    private static final long serialVersionUID = 1L;

    private String name;
    private int age;

    // 5. Mark sensitive fields as transient.
    // 'transient' variables are ignored during serialization.
    private transient String socialSecurityNumber;

    public Student(String name, int age, String ssn) {
        this.name = name;
        this.age = age;
        this.socialSecurityNumber = ssn;
    }

    // 6. Validate restored object data
    public boolean isValid() {
        return name != null && !name.isEmpty() && age > 0;
    }

    @Override
    public String toString() {
        return "Student Object [Name: " + name + ", Age: " + age +
                ", SSN (transient): " + (socialSecurityNumber == null ? "HIDDEN/NULL" : socialSecurityNumber) + "]";
    }
}

public class StudentPersistence {
    private static final String FILE_NAME = "student_record.ser";

    public static void main(String[] args) {
        // --- STEP 1: CREATE OBJECT ---
        Student studentToSave = new Student("John Doe", 22, "123-456-7890");
        System.out.println("Original Object: " + studentToSave);

        // --- STEP 2: SERIALIZATION (Saving) ---
        // Using try-with-resources for automatic stream closing
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(studentToSave); // 2. Store object state
            System.out.println("--- System: Object state saved to " + FILE_NAME + " ---");
        } catch (IOException e) {
            System.err.println("Serialization Error: " + e.getMessage());
        }

        // --- STEP 3: DESERIALIZATION (Retrieving) ---
        System.out.println("\nAttempting to retrieve data...");
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            // 3. Retrieve object data back
            // 7. Handle ClassNotFoundException (Required by readObject)
            Student restoredStudent = (Student) in.readObject();

            // 6. Validate restored object data
            if (restoredStudent.isValid()) {
                System.out.println("Restored Object: " + restoredStudent);
                System.out.println("Verification: The SSN is null because it was marked 'transient'.");
            } else {
                System.out.println("Validation Failed: The restored data is corrupt or incomplete.");
            }

        } catch (FileNotFoundException e) {
            System.err.println("Error: The file " + FILE_NAME + " was not found.");
        } catch (IOException e) {
            System.err.println("IO Error: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            // This happens if the Student class is missing from the classpath during retrieval
            System.err.println("Class Error: Student class not found.");
        }
    }
}