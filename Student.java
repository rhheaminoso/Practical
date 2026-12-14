public class Student {
    String name;
    int age;
    String course;

    void introduce(){
        System.out.println("Hello, my name is" + name + 
        ". I am " + age + " years old and I am taking the course" + course + ".");
    }

    public static void main(String[] args){
        Student student1= new Student();
        student1.name="Ros";
        student1.age=18;
        student1.course="BSIS";
        student1.introduce();

        Student student2= new Student();
        student2.name="John";
        student2.age=19;
        student2.course="BSIT";
        student2.introduce();
    

    }
}
