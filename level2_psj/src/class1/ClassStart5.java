package class1;

public class ClassStart5 {
    public static void main(String[] args) {

        Student student1 = new Student();
        student1.name="김범수";
        student1.age=18;
        student1.grade=92;

        Student student2 = new Student();
        student2.name="이나영";
        student2.age=16;
        student2.grade=80;

        //Student[] students = nwe Student[]{student1,student2}
        Student[] students={student1,student2};

        for (Student s : students) {
            System.out.println("이름"+s.name+"나이 "+s.age+"성적:"+s.grade);

        }
        }
    }


