package class1;

public class ClassStart2 {

    public static void main(String[] args) {
        String[] studentNames = {"김범수", "이나영", "차승원", "손예진"};
        int[] studentAges = {18, 16, 17, 20};
        int[] studentGrade = {92, 80, 70, 60};

        for (int i = 0; i < studentNames.length; i++) {
            System.out.println("이름" + studentNames[i] + "나이" + studentAges[i] + "성적" + studentGrade[i]);
            //itar for문 단축키

        }
    }
}

