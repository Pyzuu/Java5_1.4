public class Student {

  private String Name;
  private String LastName;
  private int Age;
  private String BirthDate;

  public Student(String name, String lastName, int age, String birthDate) {
    Name = name;
    LastName = lastName;
    Age = age;
    BirthDate = birthDate;
  }

  public String GetName() {
    return Name;
  }

  public String GetLastName() {
    return LastName;
  }

  public int GetAge() {
    return Age;
  }

  public String GetBirthDate() {
    return BirthDate;
  }

  public void SetAge(int age) {
    Age = age;
  }

  public String ToString() {
    return Name + " " + LastName + " " + Integer.toString(Age) + " " + BirthDate;
  }

  public static Student Parse(String str) {
    String[] data = str.trim().split("\\s+");
    if (data.length != 4) {
      return new Student("Parse Error", "", -1, "");
    }
    try {
      return new Student(data[0], data[1], Integer.parseInt(data[2]), data[3]);
    } catch (NumberFormatException e) {
      return new Student("Parse Error", "", -1, "");
    }
  }
}
