package selfintroductionProgram3;

class Person {
  private static int count = 0;
  private String firstName;
  // 問題1：インスタンスフィールドに「lastName」を追加
  private String lastName;
  private int age;
  private double height, weight;

  Person(String firstName, int age, double height, double weight) {
    this.firstName = firstName;
    this.age = age;
    this.height = height;
    this.weight = weight;
    Person.count++;
  }

  // 問題2：lastNameの値を引数で受け取るコンストラクタを追加で定義
  // 問題3：Person.count++; lastNameのセットを追加
  Person(String firstName, String lastName, int age, double height, double weight) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.age = age;
    this.height = height;
    this.weight = weight;
    Person.count++;
  }

  public String fullName() {
    return this.firstName + this.lastName;
  }

  public void print() {
    System.out.println("名前は" + this.fullName() + "です");
    System.out.println("年は" + this.age + "です");
  }

  public double bmi() {
    return this.weight / this.height / this.height;
  }

  public static void printCount() {
    System.out.println("合計" + Person.count + "人です");
  }
}