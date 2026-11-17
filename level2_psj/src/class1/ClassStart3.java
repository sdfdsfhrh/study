    package class1;


public class ClassStart3 {

        public static void main(String[] args) {

            Student student1 = new Student();
            student1.name="김범수";
            student1.age=18;
            student1.grade=92;

            Student student2 = new Student();
            student2.name="이나영";
            student2.age=16;
            student2.grade=80;

            System.out.println("이름"+student1.name+"나이"+student1.age+"성적"+student1.grade);
            System.out.println("이름"+student2.name+"나이"+student2.age+"성적"+student2.grade);
        }
    }
