import java.io.IOException;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    Service s = new Service();
    try (Scanner scanner = new Scanner(System.in)) {
      boolean running = true;

      while (running) {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Dodaj studenta");
        System.out.println("2. Wypisz wszystkich studentów");
        System.out.println("3. Wyszukaj studenta po imieniu");
        System.out.println("4. Usuń studenta");
        System.out.println("5. Zaktualizuj dane studenta");
        System.out.println("0. Wyjdź");

        int choice = readInt(scanner, "Wybierz opcję: ");

        try {
          switch (choice) {
            case 1:
              String name = readNoSpaces(scanner, "Podaj imię: ");
              String lastName = readNoSpaces(scanner, "Podaj nazwisko: ");
              int age = readAge(scanner, "Podaj wiek: ");
              String birthDate = readNoSpaces(scanner, "Podaj datę urodzenia (np. 15.05.2004): ");
              s.addStudent(new Student(name, lastName, age, birthDate));
              System.out.println("Student został dodany.");
              break;

            case 2:
              var students = s.getStudents();
              if (students.isEmpty()) {
                System.out.println("Baza danych jest pusta.");
              } else {
                for (Student current : students) {
                  System.out.println(current.ToString());
                }
              }
              break;

            case 3:
              String searchName = readNoSpaces(scanner, "Podaj imię do wyszukania: ");
              Student found = s.findStudentByName(searchName);
              if (found != null) {
                System.out.println("Znaleziono: " + found.ToString());
              } else {
                System.out.println("Nie znaleziono studenta o podanym imieniu.");
              }
              break;

            case 4:
              String delName = readNoSpaces(scanner, "Podaj imię studenta do usunięcia: ");
              String delLastName = readNoSpaces(scanner, "Podaj nazwisko studenta do usunięcia: ");
              if (s.deleteStudent(delName, delLastName)) {
                System.out.println("Student został usunięty.");
              } else {
                System.out.println("Nie znaleziono studenta o podanym imieniu i nazwisku.");
              }
              break;

            case 5:
              String updName = readNoSpaces(scanner, "Podaj imię studenta do aktualizacji: ");
              String updLastName = readNoSpaces(scanner, "Podaj nazwisko studenta do aktualizacji: ");
              int newAge = readAge(scanner, "Podaj nowy wiek: ");
              if (s.updateStudentAge(updName, updLastName, newAge)) {
                System.out.println("Wiek studenta został zaktualizowany.");
              } else {
                System.out.println("Nie znaleziono studenta o podanym imieniu i nazwisku.");
              }
              break;

            case 0:
              running = false;
              break;

            default:
              System.out.println("Nieprawidłowa opcja.");
              break;
          }
        } catch (IOException e) {
          System.out.println("Błąd operacji na pliku: " + e.getMessage());
        }
      }
    }
  }

  private static String readNoSpaces(Scanner scanner, String prompt) {
    while (true) {
      System.out.print(prompt);
      String input = scanner.nextLine().trim();
      if (!input.isEmpty() && !input.contains(" ")) {
        return input;
      }
      System.out.println("Wartość nie może być pusta ani zawierać spacji.");
    }
  }

  private static int readInt(Scanner scanner, String prompt) {
    while (true) {
      System.out.print(prompt);
      String input = scanner.nextLine().trim();
      try {
        return Integer.parseInt(input);
      } catch (NumberFormatException e) {
        System.out.println("Podaj poprawną liczbę całkowitą.");
      }
    }
  }

  private static int readAge(Scanner scanner, String prompt) {
    while (true) {
      int age = readInt(scanner, prompt);
      if (age >= 0) {
        return age;
      }
      System.out.println("Wiek nie może być ujemny.");
    }
  }
}
