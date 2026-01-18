import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Service service = new Service();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Dodaj studenta");
            System.out.println("2. Wyświetl studentów");
            System.out.println("3. Usuń studenta");
            System.out.println("4. Zaktualizuj wiek studenta");
            System.out.println("0. Wyjście");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Imię i nazwisko: ");
                        String name = sc.nextLine();
                        System.out.print("Wiek: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Data urodzenia: ");
                        String birth = sc.nextLine();

                        service.addStudent(new Student(name, age, birth));
                        break;

                    case 2:
                        for (Student s : service.getStudents()) {
                            System.out.println(s);
                        }
                        break;

                    case 3:
                        System.out.print("Podaj imię i nazwisko: ");
                        String removeName = sc.nextLine();
                        service.removeStudent(removeName);
                        break;

                    case 4:
                        System.out.print("Podaj imię i nazwisko: ");
                        String updateName = sc.nextLine();
                        System.out.print("Nowy wiek: ");
                        int newAge = sc.nextInt();
                        service.updateStudentAge(updateName, newAge);
                        break;

                    case 0:
                        System.exit(0);
                }
            } catch (IOException e) {
                System.out.println("Błąd pliku!");
            }
        }
    }
}
