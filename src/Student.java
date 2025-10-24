public class Student {
    String name;
    int age;
    boolean isJunior;
    char gender;
    public Student(){
        age = 0;
        isJunior = false;
        gender = 'F';
        name = "--";
    } //hdffjhd
    public void info(){
        System.out.println("your age: "+age + "your gender: "+ gender + "your name: " + name +  "also " + isJunior );
    }
}
