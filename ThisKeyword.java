// Use of this keyword
public class ThisKeyword {
    int roll;
    String name;

    public static void main(String[] args) {
        ThisKeyword obj = new ThisKeyword();
        obj.studentInfo("Aashish", 10);
    }

    public void studentInfo(String name, int roll) {
        this.name = name;
        this.roll = roll;
        System.out.println();
        System.out.println(name + " is a student. " + "His roll number is " + roll);
    }
}
