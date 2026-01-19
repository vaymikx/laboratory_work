package laba7.Example5;

public class Example5 {
    public static void main(String[] args) {
        SubClass2 subClass2 = new SubClass2("Третий аргумент", 'N');
        SubClass1 subClass1 = new SubClass1("Второй аргумент", 15);
        SupperClassExam5 supperClass = new SupperClassExam5("Главный аргумент");
        System.out.println(supperClass.toString());
    }
}
