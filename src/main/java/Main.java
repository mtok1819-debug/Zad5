/*
Kod bazowy programu Commit4_0: 
• Program dodaje do prostej bazy danych (pliku db.txt) dane odnośnie Studentów.
• Studenci dodawani są w klasie Main.
• Wszyscy studenci są wypisywani na końcu klasy Main.
• Klasa Service obsługuje odczyt i zapis do pliku bazy danych.
• Klasa Student reprezentuje pojedynczego studenta (Imię, Wiek).
*/
import java.util.Scanner;
import java.io.IOException;

class Main {
  public static void main(String[] args) {
    while(true){
  System.out.println("Wybierz opcje: 1. Dodaj studenta, 2.Wypisz studentów, 3.Usuń studenta, 4.Zmień wiek studenta, 0. Wyjscie");
     Scanner scanner = new Scanner(System.in);
    Service s = new Service();
    int option = scanner.nextInt();
    scanner.nextLine();
    switch(option) {
      case 1:
          try{
            System.out.println("Podaj imie studenta");
            String name = scanner.nextLine();
            System.out.println("Podaj nazwisko studenta");
            String surname = scanner.nextLine();
            System.out.println("Podaj wiek studenta");
            int age = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Podaj date urodzenia studenta");
            String dataurodzenia = scanner.nextLine();
            s.addStudent(new Student(name, surname, age, dataurodzenia));
            
          }
          catch(IOException e){
            System.out.println("Wystapil blad");
          }
          break;
          case 2:
            try{
              java.util.Collection<Student> students = s.getStudents();
              for(Student current : students) {
                System.out.println(current.ToString());
              }
            } catch(IOException e){
              System.out.println("Wystapil blad");
            }
            break;
          case 3:
            try{
              System. out.println("Podaj imie studenta do usuniecia");
              String name = scanner.nextLine();
              System. out.println("Podaj nazwisko studenta do usuniecia");
              String surname = scanner.nextLine();
              s.deleteStudent(name, surname);
              System.out.println("Student zostal usuniety");
            }
            catch(IOException e){
              System.out.println("Wystapil blad");
            }
            break;
          case 4:
            try{
              System. out.println("Podaj imie studenta do wyszukania");
              String name = scanner.nextLine();
              System. out.println("Podaj nazwisko studenta do wyszukania");
              String surname = scanner.nextLine();
              System. out.println("Podaj nowy wiek studenta");
              int age = scanner.nextInt();
              scanner.nextLine();
              s.updateStudent(name, surname, age);
              System.out.println("Student zostal zaktualizowany");
              
            }
            catch(IOException e){
              System.out.println("Wystapil blad");
            }
            break;
          

        
            
          case 0:
            System.out.println("Wyjscie");
            break;
    }
    }
    }
}
    
