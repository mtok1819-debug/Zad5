public class Student {

  private String Name;
  private int Age;
  private String Surname;

  public Student(String name,String surname, int age) {
    Name = name;
    Age = age;
    Surname = surname;
    
  }

  public String GetName() {return Name;}
  public int GetAge() {return Age;}
  public String GetSurname() {return Surname;}  

  public String ToString() {
    return Name + " " + Integer.toString(Age);
  }

  public static Student Parse(String str){
    String[] data = str.split(" ");
    if(data.length != 2)
      return new Student("Parse Error", "Parse Error", -1);
    return new Student(data[0], "", Integer.parseInt(data[1]));
  }
}