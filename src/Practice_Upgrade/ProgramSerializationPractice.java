package practice_Upgrade;

//WHAT: Declares the 'practice' package to organize serialization practice classes cleanly.
//WHY: Avoiding the default package prevents import issues when structuring test utilities or reusable helpers.
//WHEN: Use a named package whenever creating classes meant to be organized, imported, or maintained beyond quick throwaway snippets.
//HOW: Place this declaration as the very first non-comment statement in the file and match the folder path (src/practice/).
package practice_Upgrade;

//WHAT: Imports I/O and serialization classes from java.io.
//WHY: Serialization converts in-memory Java objects into a byte stream so they can be saved to disk or sent over a network.
//WHEN: Import these whenever persisting object state or inspecting serialized payloads in Java.
//HOW: Use FileOutputStream/FileInputStream for byte-level file access and ObjectOutputStream/ObjectInputStream for object streams.
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

//WHAT: Defines a serializable User class with username and password fields.
//WHY: Implementing Serializable is a marker contract telling the JVM this class is permitted to be serialized.
//WHEN: Implement Serializable on data/model objects that need to be written to an ObjectOutputStream.
//HOW: Add 'implements Serializable' to the class declaration; declare a serialVersionUID in production code for version control.
class UserA implements Serializable {
 // WHAT: Adds an explicit serialVersionUID for class version compatibility.
 // WHY: Without an explicit serialVersionUID, JVM-generated IDs can fail deserialization if class fields change across builds.
 // WHEN: Include this in any Serializable class used across test runs, builds, or serialized artifacts.
 // HOW: Declare 'private static final long serialVersionUID = 1L;' inside the Serializable class.
 private static final long serialVersionUID = 1L;

 String username;
 String password;

 // WHAT: Constructor initializing username and password for a UserA instance.
 // WHY: Ensures object state is populated cleanly before writing the object to the stream.
 // WHEN: Called whenever creating a new UserA object in memory.
 // HOW: Assign constructor parameters to instance fields using 'this'.
 public UserA(String username, String password) {
     this.username = username;
     this.password = password;
 }
}

//WHAT: Main runner class demonstrating both serialization and deserialization in the 'practice' package.
//WHY: Verifying round-trip deserialization confirms the byte stream was written intact and can be read back as a UserA object.
//WHEN: Run this in Eclipse/IDE or terminal while practicing Java object streams and file persistence.
//HOW: Compile with javac or run via Eclipse/IDE, then check the generated file in the project directory.
public class ProgramSerializationPractice {

 // WHAT: Entry point executing serialization to disk followed by deserialization back into memory.
 // WHY: Demonstrates the full object-to-byte-stream and byte-stream-to-object lifecycle in one place.
 // WHEN: Executed directly as a standalone Java program during practice sessions.
 // HOW: Wrap FileOutputStream/ObjectOutputStream and FileInputStream/ObjectInputStream in try-with-resources blocks.
 public static void main(String[] args) {
     // WHAT: Uses a relative file path inside the project workspace instead of a hardcoded user Desktop path.
     // WHY: Hardcoded paths tied to another user's profile fail on other machines; relative paths are portable across environments.
     // WHEN: Use relative paths for local practice files unless a specific external directory is required.
     // HOW: Pass "practice_user_data.ser" to FileOutputStream and FileInputStream.
     String filePath = "practice_user_data.ser";
     UserA emp = new UserA("rajat", "pass@123");

     // WHAT: Serializes the UserA object into a byte stream written to disk.
     // WHY: Try-with-resources automatically closes ObjectOutputStream and FileOutputStream, flushing buffers and preventing leaks.
     // WHEN: Use whenever saving a Serializable object graph to a file or stream.
     // HOW: Create FileOutputStream, wrap it in ObjectOutputStream, call writeObject(emp), and let try-with-resources close them.
     try (FileOutputStream fos = new FileOutputStream(filePath);
          ObjectOutputStream oos = new ObjectOutputStream(fos)) {
         oos.writeObject(emp);
         System.out.println("Serialized UserA to: " + filePath);
     } catch (IOException e) {
         // WHAT: Catches and reports I/O or serialization errors cleanly.
         // WHY: Prevents abrupt unhandled termination without context when file access or stream writing fails.
         // WHEN: Triggered if disk permissions, path issues, or non-serializable fields occur.
         // HOW: Log a clear message and print the stack trace during practice debugging.
         System.out.println("Error during serialization: " + e.getMessage());
         e.printStackTrace();
     }

     // WHAT: Reads the byte stream back from disk and reconstructs a UserA object.
     // WHY: Confirms that serialization produced valid, readable object data without manual stream cleanup boilerplate.
     // WHEN: Use when loading previously serialized Java objects back into memory.
     // HOW: Open FileInputStream + ObjectInputStream in try-with-resources, call readObject(), and cast back to UserA.
     try (FileInputStream fis = new FileInputStream(filePath);
          ObjectInputStream ois = new ObjectInputStream(fis)) {
         UserA restoredUser = (UserA) ois.readObject();
         System.out.println("Deserialized username: " + restoredUser.username);
     } catch (IOException | ClassNotFoundException e) {
         // WHAT: Handles I/O errors and missing/mismatched class definitions during deserialization.
         // WHY: readObject() throws both IOException and ClassNotFoundException, so both must be handled.
         // WHEN: Triggered if the file is missing/corrupted or the target class cannot be resolved.
         // HOW: Catch both exceptions in a multi-catch block and inspect the error details.
         System.out.println("Error during deserialization: " + e.getMessage());
         e.printStackTrace();
     }
 }
}