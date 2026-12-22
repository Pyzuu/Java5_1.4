import java.util.Collection;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class Service {

  public void addStudent(Student student) throws IOException {
    var f = new FileWriter("db.txt", true);
    var b = new BufferedWriter(f);
    b.append(student.ToString());
    b.newLine();
    b.close();
  }

  public Collection<Student> getStudents() throws IOException {
    var ret = new ArrayList<Student>();
    var f = new FileReader("db.txt");
    var reader = new BufferedReader(f);
    String line = "";
    while (true) {
      line = reader.readLine();
      if(line == null)
        break;
      ret.add(Student.Parse(line));
    }
    reader.close();
    return ret;
  }

  public Student findStudentByName(String name) {
    try {
      var students = getStudents();
      for (Student current : students) {
        if (current.GetAge() != -1 && current.GetName().equalsIgnoreCase(name)) {
          return current;
        }
      }
    } catch (IOException e) {
      return null;
    }
    return null;
  }

  private void saveAllStudents(Collection<Student> students) throws IOException {
    var f = new FileWriter("db.txt", false);
    var b = new BufferedWriter(f);
    for (Student current : students) {
      b.append(current.ToString());
      b.newLine();
    }
    b.close();
  }

  public boolean deleteStudent(String name, String lastName) throws IOException {
    var students = getStudents();
    var remaining = new ArrayList<Student>();
    boolean removed = false;

    for (Student current : students) {
      if (current.GetAge() == -1) {
        continue;
      }
      if (!removed
          && current.GetName().equalsIgnoreCase(name)
          && current.GetLastName().equalsIgnoreCase(lastName)) {
        removed = true;
        continue;
      }
      remaining.add(current);
    }

    if (removed) {
      saveAllStudents(remaining);
    }
    return removed;
  }

  public boolean updateStudentAge(String name, String lastName, int newAge) throws IOException {
    var students = getStudents();
    var updatedList = new ArrayList<Student>();
    boolean updated = false;

    for (Student current : students) {
      if (current.GetAge() == -1) {
        continue;
      }
      if (!updated
          && current.GetName().equalsIgnoreCase(name)
          && current.GetLastName().equalsIgnoreCase(lastName)) {
        current.SetAge(newAge);
        updated = true;
      }
      updatedList.add(current);
    }

    if (updated) {
      saveAllStudents(updatedList);
    }
    return updated;
  }
}
